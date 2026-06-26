package com.codegroup.api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de requisição para associar um membro a um projeto.
 * <p>
 * Permite adicionar um membro existente (do serviço mock externo)
 * a um projeto específico, respeitando as regras de negócio de
 * capacidade máxima de membros por projeto e de projetos por membro.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see com.codegroup.api.controller.ProjectController
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectMemberRequest {

    /**
     * Identificador do membro no serviço externo de membros.
     * Deve corresponder a um ID válido retornado pelo endpoint
     * {@code GET /api/membros}. Campo obrigatório e positivo.
     */
    @NotNull(message = "{validation.member.id.notnull}")
    @Positive(message = "{validation.member.id.positive}")
    private Long memberId;
}
