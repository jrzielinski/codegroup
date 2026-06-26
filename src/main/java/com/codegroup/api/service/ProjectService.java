package com.codegroup.api.service;

import com.codegroup.api.dto.PortfolioSummaryResponse;
import com.codegroup.api.dto.ProjectMemberResponse;
import com.codegroup.api.dto.ProjectRequest;
import com.codegroup.api.dto.ProjectResponse;
import com.codegroup.api.model.Project;
import com.codegroup.api.model.ProjectMember;
import com.codegroup.api.model.ProjectStatus;
import com.codegroup.api.model.RiskClassification;
import com.codegroup.api.repository.ProjectMemberRepository;
import com.codegroup.api.repository.ProjectRepository;
import com.codegroup.api.utils.ProjectConstants;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Serviço responsável pelo gerenciamento de projetos no portfólio.
 * <p>
 * Implementa as regras de negócio para operações CRUD de projetos,
 * transições de status (workflow sequencial), associação de membros
 * e geração de relatórios do portfólio. Todas as operações são
 * transacionais para garantir a consistência dos dados.
 * </p>
 *
 * <p><b>Regras de negócio implementadas:</b></p>
 * <ul>
 *   <li>Workflow de status: PLANEJADO → EM_ANDAMENTO → CONCLUIDO (ou CANCELADO)</li>
 *   <li>Classificação dinâmica de risco (orçamento + duração)</li>
 *   <li>Mínimo de 1 e máximo de 10 membros por projeto</li>
 *   <li>Máximo de 3 projetos por membro</li>
 *   <li>Não permite membros duplicados no mesmo projeto</li>
 * </ul>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see Project
 * @see ProjectRepository
 * @see RiskClassificationService
 */
@Service
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMemberRepository projectMemberRepository;
    private final RiskClassificationService riskClassificationService;
    private final MemberMockService memberMockService;

    /**
     * Construtor para injeção de dependências.
     *
     * @param projectRepository repositório de projetos
     * @param projectMemberRepository repositório de associações membro-projeto
     * @param riskClassificationService serviço de classificação de risco
     * @param memberMockService serviço mock de membros
     */
    public ProjectService(ProjectRepository projectRepository,
                          ProjectMemberRepository projectMemberRepository,
                          RiskClassificationService riskClassificationService,
                          MemberMockService memberMockService) {
        this.projectRepository = projectRepository;
        this.projectMemberRepository = projectMemberRepository;
        this.riskClassificationService = riskClassificationService;
        this.memberMockService = memberMockService;
    }

    /**
     * Lista todos os projetos cadastrados no portfólio.
     *
     * @return lista de {@link ProjectResponse} com todos os projetos
     */
    @Transactional(readOnly = true)
    public List<ProjectResponse> listAll() {
        return projectRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Busca um projeto pelo seu identificador único.
     *
     * @param id o identificador do projeto
     * @return o {@link ProjectResponse} correspondente ao projeto encontrado
     * @throws EntityNotFoundException se nenhum projeto com o ID informado existir
     */
    @Transactional(readOnly = true)
    public ProjectResponse findById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Projeto não encontrado: " + id));
        return toResponse(project);
    }

    /**
     * Cria um novo projeto no portfólio.
     * <p>
     * O status é definido como {@link ProjectStatus#PLANEJADO} e a
     * classificação de risco é calculada dinamicamente com base no
     * orçamento e na duração informados.
     * </p>
     *
     * @param request os dados do projeto a ser criado
     * @return o {@link ProjectResponse} do projeto recém-criado
     */
    public ProjectResponse create(ProjectRequest request) {
        RiskClassification risco = riskClassificationService.classify(
                request.getOrcamento(), request.getDataInicio(), request.getDataFim());

        Project project = Project.builder()
                .nome(request.getNome())
                .descricao(request.getDescricao())
                .dataInicio(request.getDataInicio())
                .dataFim(request.getDataFim())
                .orcamento(request.getOrcamento())
                .gerente(request.getGerente())
                .status(ProjectStatus.PLANEJADO)
                .risco(risco)
                .build();

        project = projectRepository.save(project);
        return toResponse(project);
    }

    /**
     * Atualiza os dados de um projeto existente.
     * <p>
     * A classificação de risco é recalculada com base nos novos dados
     * de orçamento e duração. O status não é alterado por este método.
     * </p>
     *
     * @param id o identificador do projeto a ser atualizado
     * @param request os novos dados do projeto
     * @return o {@link ProjectResponse} com os dados atualizados
     * @throws EntityNotFoundException se o projeto não for encontrado
     */
    public ProjectResponse update(Long id, ProjectRequest request) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Projeto não encontrado: " + id));

        RiskClassification risco = riskClassificationService.classify(
                request.getOrcamento(), request.getDataInicio(), request.getDataFim());

        project.setNome(request.getNome());
        project.setDescricao(request.getDescricao());
        project.setDataInicio(request.getDataInicio());
        project.setDataFim(request.getDataFim());
        project.setOrcamento(request.getOrcamento());
        project.setGerente(request.getGerente());
        project.setRisco(risco);

        project = projectRepository.save(project);
        return toResponse(project);
    }

    /**
     * Remove um projeto do portfólio.
     *
     * @param id o identificador do projeto a ser removido
     * @throws EntityNotFoundException se o projeto não for encontrado
     */
    public void delete(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new EntityNotFoundException("Projeto não encontrado: " + id);
        }
        projectRepository.deleteById(id);
    }

    /**
     * Transiciona o status de um projeto seguindo o workflow sequencial.
     * <p>
     * As transições válidas são:
     * <ul>
     *   <li>{@link ProjectStatus#PLANEJADO} → {@link ProjectStatus#EM_ANDAMENTO}</li>
     *   <li>{@link ProjectStatus#EM_ANDAMENTO} → {@link ProjectStatus#CONCLUIDO}</li>
     *   <li>Qualquer estado ativo → {@link ProjectStatus#CANCELADO}</li>
     * </ul>
     * </p>
     *
     * @param id o identificador do projeto
     * @param novoStatus o novo status desejado
     * @return o {@link ProjectResponse} com o status atualizado
     * @throws EntityNotFoundException se o projeto não for encontrado
     * @throws IllegalArgumentException se a transição de status for inválida
     */
    public ProjectResponse updateStatus(Long id, ProjectStatus novoStatus) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Projeto não encontrado: " + id));

        ProjectStatus atual = project.getStatus();

        // Valida transição
        boolean valida = switch (atual) {
            case PLANEJADO -> novoStatus == ProjectStatus.EM_ANDAMENTO || novoStatus == ProjectStatus.CANCELADO;
            case EM_ANDAMENTO -> novoStatus == ProjectStatus.CONCLUIDO || novoStatus == ProjectStatus.CANCELADO;
            case CONCLUIDO, CANCELADO -> false;
        };

        if (!valida) {
            throw new IllegalArgumentException(
                    "Transição inválida de " + atual + " para " + novoStatus);
        }

        project.setStatus(novoStatus);
        project = projectRepository.save(project);
        return toResponse(project);
    }

    /**
     * Adiciona um membro a um projeto.
     * <p>
     * Valida as seguintes regras de negócio:
     * <ul>
     *   <li>O membro deve existir no serviço mock externo</li>
     *   <li>O projeto não pode exceder 10 membros</li>
     *   <li>O membro não pode estar em mais de 3 projetos</li>
     *   <li>O membro não pode ser duplicado no mesmo projeto</li>
     * </ul>
     * </p>
     *
     * @param projectId o identificador do projeto
     * @param memberId o identificador do membro a ser adicionado
     * @return o {@link ProjectResponse} com o membro adicionado
     * @throws EntityNotFoundException se o projeto ou membro não forem encontrados
     * @throws IllegalArgumentException se alguma regra de negócio for violada
     */
    public ProjectResponse addMember(Long projectId, Long memberId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Projeto não encontrado: " + projectId));

        // Verifica se o membro existe
        var memberOpt = memberMockService.findById(memberId);
        if (memberOpt.isEmpty()) {
            throw new IllegalArgumentException("Membro não encontrado: " + memberId);
        }

        // Valida limite de membros no projeto (máx 10)
        if (project.getMembros().size() >= ProjectConstants.MAX_MEMBROS_POR_PROJETO) {
            throw new IllegalArgumentException(
                    "Projeto já possui o máximo de " + ProjectConstants.MAX_MEMBROS_POR_PROJETO + " membros");
        }

        // Valida duplicidade
        if (projectMemberRepository.existsByProjectIdAndMemberId(projectId, memberId)) {
            throw new IllegalArgumentException("Membro já está associado a este projeto");
        }

        // Valida limite de projetos por membro (máx 3)
        long projetosDoMembro = projectMemberRepository.countByMemberId(memberId);
        if (projetosDoMembro >= ProjectConstants.MAX_PROJETOS_POR_MEMBRO) {
            throw new IllegalArgumentException(
                    "Membro já está associado ao máximo de " + ProjectConstants.MAX_PROJETOS_POR_MEMBRO + " projetos");
        }

        var memberData = memberOpt.get();
        ProjectMember projectMember = ProjectMember.builder()
                .project(project)
                .memberId(memberData.getId())
                .memberNome(memberData.getNome())
                .memberCargo(memberData.getCargo())
                .memberEmail(memberData.getEmail())
                .build();

        project.getMembros().add(projectMember);
        project = projectRepository.save(project);

        return toResponse(project);
    }

    /**
     * Remove um membro de um projeto.
     * <p>
     * Valida que o projeto mantenha no mínimo 1 membro após a remoção.
     * </p>
     *
     * @param projectId o identificador do projeto
     * @param memberId o identificador do membro a ser removido
     * @return o {@link ProjectResponse} com o membro removido
     * @throws EntityNotFoundException se o projeto não for encontrado
     * @throws IllegalArgumentException se a remoção violar a regra de mínimo de membros
     */
    public ProjectResponse removeMember(Long projectId, Long memberId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Projeto não encontrado: " + projectId));

        // Valida mínimo de 1 membro
        if (project.getMembros().size() <= 1) {
            throw new IllegalArgumentException("Projeto deve ter pelo menos 1 membro");
        }

        projectMemberRepository.deleteByProjectIdAndMemberId(projectId, memberId);

        // Recarrega o projeto para refletir a remoção
        project = projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Projeto não encontrado: " + projectId));

        return toResponse(project);
    }

    /**
     * Gera um resumo consolidado do portfólio de projetos.
     * <p>
     * O resumo inclui:
     * <ul>
     *   <li>Total de projetos por status (planejados, em andamento, concluídos, cancelados)</li>
     *   <li>Total de projetos em risco alto</li>
     *   <li>Orçamento total dos projetos ativos</li>
     * </ul>
     * </p>
     *
     * @return o {@link PortfolioSummaryResponse} com as métricas do portfólio
     */
    @Transactional(readOnly = true)
    public PortfolioSummaryResponse getPortfolioSummary() {
        List<Project> allProjects = projectRepository.findAll();

        long total = allProjects.size();
        long planejados = countByStatus(allProjects, ProjectStatus.PLANEJADO);
        long emAndamento = countByStatus(allProjects, ProjectStatus.EM_ANDAMENTO);
        long concluidos = countByStatus(allProjects, ProjectStatus.CONCLUIDO);
        long cancelados = countByStatus(allProjects, ProjectStatus.CANCELADO);
        long altoRisco = allProjects.stream()
                .filter(p -> p.getRisco() == RiskClassification.ALTO)
                .filter(p -> p.getStatus() != ProjectStatus.CANCELADO)
                .count();

        return PortfolioSummaryResponse.builder()
                .totalProjetos(total)
                .planejados(planejados)
                .emAndamento(emAndamento)
                .concluidos(concluidos)
                .cancelados(cancelados)
                .totalAltoRisco(altoRisco)
                .orcamentoTotalAtivos(projectRepository.sumActiveBudget().orElse(java.math.BigDecimal.ZERO))
                .build();
    }

    /**
     * Conta quantos projetos possuem um determinado status em uma lista.
     *
     * @param projects a lista de projetos
     * @param status o status a ser contado
     * @return o número de projetos com o status informado
     */
    private long countByStatus(List<Project> projects, ProjectStatus status) {
        return projects.stream().filter(p -> p.getStatus() == status).count();
    }

    /**
     * Converte uma entidade {@link Project} em um DTO {@link ProjectResponse}.
     *
     * @param project a entidade a ser convertida
     * @return o DTO com os dados do projeto
     */
    private ProjectResponse toResponse(Project project) {
        List<ProjectMemberResponse> membros = project.getMembros().stream()
                .map(this::toMemberResponse)
                .toList();

        return ProjectResponse.builder()
                .id(project.getId())
                .nome(project.getNome())
                .descricao(project.getDescricao())
                .dataInicio(project.getDataInicio())
                .dataFim(project.getDataFim())
                .orcamento(project.getOrcamento())
                .gerente(project.getGerente())
                .status(project.getStatus())
                .risco(project.getRisco())
                .membros(membros)
                .build();
    }

    /**
     * Converte uma entidade {@link ProjectMember} em um DTO {@link ProjectMemberResponse}.
     *
     * @param member a entidade a ser convertida
     * @return o DTO com os dados do membro
     */
    private ProjectMemberResponse toMemberResponse(ProjectMember member) {
        return ProjectMemberResponse.builder()
                .id(member.getId())
                .memberId(member.getMemberId())
                .memberNome(member.getMemberNome())
                .memberCargo(member.getMemberCargo())
                .memberEmail(member.getMemberEmail())
                .build();
    }
}
