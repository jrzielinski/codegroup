package com.codegroup.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de resposta contendo os dados de um membro do serviço mock externo.
 * <p>
 * Representa um membro da organização retornado pelo endpoint público
 * {@code GET /api/membros}. Este DTO é utilizado exclusivamente para
 * consulta aos membros disponíveis, não para associação a projetos.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see com.codegroup.api.controller.MemberController
 * @see com.codegroup.api.service.MemberMockService
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberResponse {

    /**
     * Identificador único do membro no serviço mock externo.
     */
    private Long id;

    /**
     * Nome completo do membro da organização.
     */
    private String nome;

    /**
     * Cargo do membro na organização (ex: Desenvolvedor, Analista).
     */
    private String cargo;

    /**
     * E-mail corporativo do membro.
     */
    private String email;

    /**
     * Departamento ao qual o membro pertence na organização.
     */
    private String departamento;
}
