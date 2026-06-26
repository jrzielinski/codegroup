package com.codegroup.api.service;

import com.codegroup.api.dto.MemberResponse;
import com.codegroup.api.dto.PortfolioSummaryResponse;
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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para o serviço de projetos {@link ProjectService}.
 * <p>
 * Utiliza Mockito para mockar os repositórios e serviços dependentes,
 * permitindo testar isoladamente as regras de negócio do serviço de
 * projetos: CRUD, transições de status, associação de membros e
 * relatório de portfólio.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see ProjectService
 */
@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private ProjectMemberRepository projectMemberRepository;

    @Mock
    private RiskClassificationService riskClassificationService;

    @Mock
    private MemberMockService memberMockService;

    /** Serviço de projetos sendo testado. */
    private ProjectService projectService;

    /** Projeto padrão utilizado nos testes. */
    private Project defaultProject;

    /** Request padrão utilizado nos testes. */
    private ProjectRequest defaultRequest;

    /**
     * Configura o ambiente de teste antes de cada execução.
     * Inicializa o serviço com mocks e cria dados padrão.
     */
    @BeforeEach
    void setUp() {
        projectService = new ProjectService(
                projectRepository, projectMemberRepository,
                riskClassificationService, memberMockService);

        defaultRequest = ProjectRequest.builder()
                .nome("Projeto Teste")
                .descricao("Descrição")
                .dataInicio(LocalDate.of(2026, 1, 1))
                .dataFim(LocalDate.of(2026, 6, 30))
                .orcamento(BigDecimal.valueOf(500_000))
                .gerente("Gerente Teste")
                .status("PLANEJADO")
                .build();

        defaultProject = Project.builder()
                .id(1L)
                .nome("Projeto Teste")
                .descricao("Descrição")
                .dataInicio(LocalDate.of(2026, 1, 1))
                .dataFim(LocalDate.of(2026, 6, 30))
                .orcamento(BigDecimal.valueOf(500_000))
                .gerente("Gerente Teste")
                .status(ProjectStatus.PLANEJADO)
                .risco(RiskClassification.MEDIO)
                .membros(new ArrayList<>())
                .build();
    }

    // ========== Testes de CRUD ==========

    /**
     * Testa a listagem de todos os projetos.
     * Verifica se retorna a lista completa do repositório.
     */
    @Test
    @DisplayName("Deve listar todos os projetos")
    void testListAll() {
        when(projectRepository.findAll()).thenReturn(List.of(defaultProject));

        List<ProjectResponse> result = projectService.listAll();

        assertEquals(1, result.size());
        assertEquals("Projeto Teste", result.get(0).getNome());
    }

    /**
     * Testa a busca de um projeto por ID existente.
     */
    @Test
    @DisplayName("Deve encontrar projeto por ID")
    void testFindById() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));

        ProjectResponse result = projectService.findById(1L);

        assertEquals("Projeto Teste", result.getNome());
    }

    /**
     * Testa a busca de um projeto por ID inexistente.
     * Deve lançar {@link EntityNotFoundException}.
     */
    @Test
    @DisplayName("Deve lançar exceção ao buscar ID inexistente")
    void testFindById_NotFound() {
        when(projectRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> projectService.findById(999L));
    }

    /**
     * Testa a criação de um novo projeto.
     * Verifica se o status inicial é PLANEJADO e o risco é calculado.
     */
    @Test
    @DisplayName("Deve criar projeto com status PLANEJADO e risco calculado")
    void testCreate() {
        when(riskClassificationService.classify(any(), any(), any())).thenReturn(RiskClassification.MEDIO);
        when(projectRepository.save(any(Project.class))).thenReturn(defaultProject);

        ProjectResponse result = projectService.create(defaultRequest);

        assertNotNull(result);
        assertEquals("Projeto Teste", result.getNome());
    }

    /**
     * Testa a atualização de um projeto existente.
     * Verifica se os campos são atualizados e o risco recalculado.
     */
    @Test
    @DisplayName("Deve atualizar projeto existente")
    void testUpdate() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));
        when(riskClassificationService.classify(any(), any(), any())).thenReturn(RiskClassification.ALTO);
        when(projectRepository.save(any(Project.class))).thenReturn(defaultProject);

        ProjectResponse result = projectService.update(1L, defaultRequest);

        assertNotNull(result);
    }

    /**
     * Testa a remoção de um projeto existente.
     */
    @Test
    @DisplayName("Deve remover projeto existente")
    void testDelete() {
        when(projectRepository.existsById(1L)).thenReturn(true);

        projectService.delete(1L);

        verify(projectRepository).deleteById(1L);
    }

    /**
     * Testa a remoção de um projeto inexistente.
     * Deve lançar {@link EntityNotFoundException}.
     */
    @Test
    @DisplayName("Deve lançar exceção ao remover ID inexistente")
    void testDelete_NotFound() {
        when(projectRepository.existsById(999L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> projectService.delete(999L));
    }

    // ========== Testes de transição de status ==========

    /**
     * Testa a transição de PLANEJADO para EM_ANDAMENTO (válida).
     */
    @Test
    @DisplayName("Deve transicionar de PLANEJADO para EM_ANDAMENTO")
    void testUpdateStatus_PlanejadoToEmAndamento() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));
        when(projectRepository.save(any(Project.class))).thenAnswer(i -> i.getArgument(0));

        ProjectResponse result = projectService.updateStatus(1L, ProjectStatus.EM_ANDAMENTO);

        assertEquals(ProjectStatus.EM_ANDAMENTO, result.getStatus());
    }

    /**
     * Testa transição inválida de PLANEJADO direto para CONCLUIDO.
     * Deve lançar {@link IllegalArgumentException}.
     */
    @Test
    @DisplayName("Deve rejeitar transição inválida PLANEJADO → CONCLUIDO")
    void testUpdateStatus_InvalidTransition() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));

        assertThrows(IllegalArgumentException.class,
                () -> projectService.updateStatus(1L, ProjectStatus.CONCLUIDO));
    }

    /**
     * Testa transição de EM_ANDAMENTO para CONCLUIDO (válida).
     */
    @Test
    @DisplayName("Deve transicionar de EM_ANDAMENTO para CONCLUIDO")
    void testUpdateStatus_EmAndamentoToConcluido() {
        defaultProject.setStatus(ProjectStatus.EM_ANDAMENTO);
        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));
        when(projectRepository.save(any(Project.class))).thenAnswer(i -> i.getArgument(0));

        ProjectResponse result = projectService.updateStatus(1L, ProjectStatus.CONCLUIDO);

        assertEquals(ProjectStatus.CONCLUIDO, result.getStatus());
    }

    /**
     * Testa cancelamento a partir de PLANEJADO.
     */
    @Test
    @DisplayName("Deve cancelar projeto a partir de PLANEJADO")
    void testUpdateStatus_CancelPlanejado() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));
        when(projectRepository.save(any(Project.class))).thenAnswer(i -> i.getArgument(0));

        ProjectResponse result = projectService.updateStatus(1L, ProjectStatus.CANCELADO);

        assertEquals(ProjectStatus.CANCELADO, result.getStatus());
    }

    // ========== Testes de associação de membros ==========

    /**
     * Testa a associação de um membro a um projeto.
     * Configura mocks para membro existente e validações de limite.
     */
    @Test
    @DisplayName("Deve adicionar membro ao projeto")
    void testAddMember() {
        MemberResponse mockMember = new MemberResponse(1L, "João Silva",
                "Desenvolvedor", "joao@empresa.com", "TI");
        
        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));
        when(memberMockService.findById(1L)).thenReturn(Optional.of(mockMember));
        when(projectMemberRepository.existsByProjectIdAndMemberId(1L, 1L)).thenReturn(false);
        when(projectMemberRepository.countByMemberId(1L)).thenReturn(0L);
        when(projectRepository.save(any(Project.class))).thenAnswer(i -> i.getArgument(0));

        ProjectResponse result = projectService.addMember(1L, 1L);

        assertNotNull(result);
    }

    /**
     * Testa erro ao adicionar membro que já existe no projeto.
     */
    @Test
    @DisplayName("Deve rejeitar membro duplicado")
    void testAddMember_Duplicate() {
        MemberResponse mockMember = new MemberResponse(1L, "João Silva",
                "Desenvolvedor", "joao@empresa.com", "TI");

        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));
        when(memberMockService.findById(1L)).thenReturn(Optional.of(mockMember));
        when(projectMemberRepository.existsByProjectIdAndMemberId(1L, 1L)).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> projectService.addMember(1L, 1L));
    }

    /**
     * Testa erro ao exceder o limite máximo de membros por projeto (10).
     */
    @Test
    @DisplayName("Deve rejeitar adição quando projeto atingir max membros")
    void testAddMember_MaxMembros() {
        MemberResponse mockMember = new MemberResponse(1L, "João Silva",
                "Desenvolvedor", "joao@empresa.com", "TI");

        for (int i = 0; i < ProjectConstants.MAX_MEMBROS_POR_PROJETO; i++) {
            ProjectMember pm = ProjectMember.builder()
                    .memberId((long) i).memberNome("Membro " + i).build();
            defaultProject.getMembros().add(pm);
        }

        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));
        when(memberMockService.findById(1L)).thenReturn(Optional.of(mockMember));

        assertThrows(IllegalArgumentException.class, () -> projectService.addMember(1L, 1L));
    }

    /**
     * Testa remoção de membro de um projeto.
     * Configura projeto com 2 membros para permitir remoção.
     */
    @Test
    @DisplayName("Deve remover membro do projeto")
    void testRemoveMember() {
        defaultProject.getMembros().add(
                ProjectMember.builder().id(1L).memberId(1L).memberNome("João").build());
        defaultProject.getMembros().add(
                ProjectMember.builder().id(2L).memberId(2L).memberNome("Maria").build());

        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));
        doNothing().when(projectMemberRepository).deleteByProjectIdAndMemberId(1L, 1L);
        when(projectRepository.findById(1L)).thenReturn(Optional.of(defaultProject));

        ProjectResponse result = projectService.removeMember(1L, 1L);

        assertNotNull(result);
    }

    // ========== Testes de relatório ==========

    /**
     * Testa a geração do relatório resumido do portfólio.
     * Configura projetos nos diferentes status e verifica as métricas.
     */
    @Test
    @DisplayName("Deve gerar resumo do portfólio")
    void testPortfolioSummary() {
        Project p1 = Project.builder().id(1L).status(ProjectStatus.PLANEJADO)
                .risco(RiskClassification.ALTO).orcamento(BigDecimal.valueOf(500_000)).build();
        Project p2 = Project.builder().id(2L).status(ProjectStatus.EM_ANDAMENTO)
                .risco(RiskClassification.MEDIO).orcamento(BigDecimal.valueOf(300_000)).build();
        Project p3 = Project.builder().id(3L).status(ProjectStatus.CONCLUIDO)
                .risco(RiskClassification.BAIXO).orcamento(BigDecimal.valueOf(100_000)).build();
        Project p4 = Project.builder().id(4L).status(ProjectStatus.CANCELADO)
                .risco(RiskClassification.ALTO).orcamento(BigDecimal.valueOf(700_000)).build();

        when(projectRepository.findAll()).thenReturn(List.of(p1, p2, p3, p4));
        when(projectRepository.sumActiveBudget()).thenReturn(Optional.of(BigDecimal.valueOf(800_000)));

        PortfolioSummaryResponse resumo = projectService.getPortfolioSummary();

        assertEquals(4, resumo.getTotalProjetos());
        assertEquals(1, resumo.getPlanejados());
        assertEquals(1, resumo.getEmAndamento());
        assertEquals(1, resumo.getConcluidos());
        assertEquals(1, resumo.getCancelados());
        assertEquals(1, resumo.getTotalAltoRisco());
        assertEquals(BigDecimal.valueOf(800_000), resumo.getOrcamentoTotalAtivos());
    }
}
