package com.codegroup.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidade JPA que representa a associação entre um membro e um projeto.
 * <p>
 * Esta entidade funciona como uma tabela de junção (join table) entre a entidade
 * {@link Project} e os membros armazenados no serviço mock externo
 * ({@link com.codegroup.api.service.MemberMockService}). Como os membros são
 * fornecidos por uma API externa simulada, esta entidade armazena uma cópia
 * local dos dados do membro no momento da associação, garantindo a consistência
 * dos dados mesmo se o serviço externo sofrer alterações.
 * </p>
 *
 * <p><b>Regras de associação:</b></p>
 * <ul>
 *   <li>Um projeto deve ter entre 1 e 10 membros</li>
 *   <li>Um membro (identificado pelo memberId) pode estar em no máximo 3 projetos</li>
 *   <li>Não pode haver o mesmo membro associado duas vezes ao mesmo projeto</li>
 * </ul>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see Project
 */
@Entity
@Table(name = "projeto_membros")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectMember {

    /**
     * Identificador único da associação. Gerado automaticamente pelo banco
     * de dados utilizando a estratégia de auto-incremento (IDENTITY).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Projeto ao qual o membro está associado. Define a relação muitos-para-um
     * com a entidade {@link Project}, onde cada membro pertence a um único
     * projeto, mas um projeto pode ter múltiplos membros.
     */
    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    /**
     * Identificador do membro no serviço externo de membros.
     * Referencia o ID utilizado pelo {@link com.codegroup.api.service.MemberMockService}
     * para identificar unicamente cada membro da organização.
     */
    private Long memberId;

    /**
     * Nome do membro no momento da associação ao projeto.
     * Armazenado localmente para garantir a integridade dos dados
     * históricos mesmo após alterações no serviço externo.
     */
    private String memberNome;

    /**
     * Cargo do membro no momento da associação ao projeto.
     * Exemplos: Desenvolvedor, Analista, Gerente de Projetos, etc.
     */
    private String memberCargo;

    /**
     * E-mail corporativo do membro no momento da associação ao projeto.
     * Utilizado para comunicação e notificações relacionadas ao projeto.
     */
    private String memberEmail;
}
