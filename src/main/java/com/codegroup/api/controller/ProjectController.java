package com.codegroup.api.controller;

import com.codegroup.api.dto.ProjectMemberRequest;
import com.codegroup.api.dto.ProjectRequest;
import com.codegroup.api.dto.ProjectResponse;
import com.codegroup.api.model.ProjectStatus;
import com.codegroup.api.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador REST responsável pelas operações de gerenciamento de projetos.
 * <p>
 * Expõe endpoints para criar, listar, atualizar, remover e transicionar
 * o status de projetos, além de gerenciar a associação de membros a projetos.
 * Todas as operações exigem autenticação via JWT.
 * </p>
 *
 * <p><b>Endpoints:</b></p>
 * <ul>
 *   <li>{@code GET /api/projetos} — Listar todos os projetos</li>
 *   <li>{@code GET /api/projetos/{id}} — Buscar projeto por ID</li>
 *   <li>{@code POST /api/projetos} — Criar novo projeto</li>
 *   <li>{@code PUT /api/projetos/{id}} — Atualizar projeto</li>
 *   <li>{@code DELETE /api/projetos/{id}} — Remover projeto</li>
 *   <li>{@code PATCH /api/projetos/{id}/status} — Transicionar status</li>
 *   <li>{@code POST /api/projetos/{id}/membros} — Adicionar membro</li>
 *   <li>{@code DELETE /api/projetos/{id}/membros/{memberId}} — Remover membro</li>
 * </ul>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see ProjectService
 */
@RestController
@RequestMapping("/api/projetos")
public class ProjectController {

    private final ProjectService projectService;

    /**
     * Construtor para injeção de dependência do serviço de projetos.
     *
     * @param projectService serviço de gerenciamento de projetos
     */
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /**
     * Retorna a lista de todos os projetos cadastrados no portfólio.
     *
     * @return lista de {@link ProjectResponse} com todos os projetos
     */
    @GetMapping
    public ResponseEntity<List<ProjectResponse>> listAll() {
        return ResponseEntity.ok(projectService.listAll());
    }

    /**
     * Busca um projeto específico pelo seu identificador único.
     *
     * @param id o identificador do projeto (passado na URL)
     * @return o {@link ProjectResponse} do projeto encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.findById(id));
    }

    /**
     * Cria um novo projeto no portfólio.
     * <p>
     * O status inicial é definido como {@code PLANEJADO} e a classificação
     * de risco é calculada automaticamente com base no orçamento e nas datas.
     * </p>
     *
     * @param request os dados do projeto a ser criado (validados via Bean Validation)
     * @return o {@link ProjectResponse} do projeto criado com status HTTP 201 (Created)
     */
    @PostMapping
    public ResponseEntity<ProjectResponse> create(@Valid @RequestBody ProjectRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.create(request));
    }

    /**
     * Atualiza os dados de um projeto existente.
     * <p>
     * A classificação de risco é recalculada com base nos novos dados.
     * O status do projeto não é alterado por este endpoint.
     * </p>
     *
     * @param id o identificador do projeto a ser atualizado
     * @param request os novos dados do projeto
     * @return o {@link ProjectResponse} com os dados atualizados
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> update(@PathVariable Long id,
                                                   @Valid @RequestBody ProjectRequest request) {
        return ResponseEntity.ok(projectService.update(id, request));
    }

    /**
     * Remove um projeto do portfólio.
     *
     * @param id o identificador do projeto a ser removido
     * @return resposta HTTP 204 (No Content) em caso de sucesso
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        projectService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Transiciona o status de um projeto seguindo o workflow sequencial.
     * <p>
     * As transições válidas são:
     * <ul>
     *   <li>PLANEJADO → EM_ANDAMENTO</li>
     *   <li>EM_ANDAMENTO → CONCLUIDO</li>
     *   <li>Qualquer estado ativo → CANCELADO</li>
     * </ul>
     * </p>
     *
     * @param id o identificador do projeto
     * @param request mapa contendo o campo "status" com o novo status desejado
     * @return o {@link ProjectResponse} com o status atualizado
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<ProjectResponse> updateStatus(@PathVariable Long id,
                                                         @RequestBody ProjectStatus status) {
        return ResponseEntity.ok(projectService.updateStatus(id, status));
    }

    /**
     * Adiciona um membro a um projeto.
     * <p>
     * Valida as regras de negócio: membro existente, limite de 10 membros
     * por projeto, máximo de 3 projetos por membro e sem duplicidade.
     * </p>
     *
     * @param id o identificador do projeto
     * @param request os dados contendo o ID do membro a ser adicionado
     * @return o {@link ProjectResponse} com o membro adicionado
     */
    @PostMapping("/{id}/membros")
    public ResponseEntity<ProjectResponse> addMember(@PathVariable Long id,
                                                      @Valid @RequestBody ProjectMemberRequest request) {
        return ResponseEntity.ok(projectService.addMember(id, request.getMemberId()));
    }

    /**
     * Remove um membro de um projeto.
     * <p>
     * Valida que o projeto mantenha no mínimo 1 membro após a remoção.
     * </p>
     *
     * @param id o identificador do projeto
     * @param memberId o identificador do membro a ser removido
     * @return o {@link ProjectResponse} com o membro removido
     */
    @DeleteMapping("/{id}/membros/{memberId}")
    public ResponseEntity<ProjectResponse> removeMember(@PathVariable Long id,
                                                         @PathVariable Long memberId) {
        return ResponseEntity.ok(projectService.removeMember(id, memberId));
    }
}
