package com.codegroup.api.dto;

import com.codegroup.api.model.ProjectMember;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de resposta contendo os dados de um membro associado a um projeto.
 * <p>
 * Representa a associação entre um membro e um projeto no retorno das
 * consultas. Os dados do membro (nome, cargo, e-mail) são cópia das
 * informações do serviço externo no momento da associação.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see ProjectMember
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectMemberResponse {

    /**
     * Identificador único da associação no banco de dados.
     */
    private Long id;

    /**
     * Identificador do membro no serviço externo de membros.
     */
    private Long memberId;

    /**
     * Nome do membro no momento da associação ao projeto.
     */
    private String memberNome;

    /**
     * Cargo do membro no momento da associação ao projeto.
     */
    private String memberCargo;

    /**
     * E-mail corporativo do membro no momento da associação ao projeto.
     */
    private String memberEmail;
}
