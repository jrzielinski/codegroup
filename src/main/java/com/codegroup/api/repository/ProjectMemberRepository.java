package com.codegroup.api.repository;

import com.codegroup.api.model.ProjectMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório JPA para a entidade {@link ProjectMember}.
 * <p>
 * Fornece operações CRUD para a associação entre membros e projetos,
 * incluindo consultas para verificação de duplicidade, contagem de
 * projetos por membro e remoção de associações específicas.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see ProjectMember
 */
@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, Long> {

    /**
     * Verifica se um determinado membro já está associado a um projeto específico.
     * <p>
     * Utilizado para garantir a unicidade da associação, evitando que o mesmo
     * membro seja adicionado duas vezes ao mesmo projeto.
     * </p>
     *
     * @param projectId o identificador do projeto
     * @param memberId o identificador do membro
     * @return {@code true} se o membro já estiver associado ao projeto,
     *         {@code false} caso contrário
     */
    boolean existsByProjectIdAndMemberId(Long projectId, Long memberId);

    /**
     * Conta quantos projetos um determinado membro está associado.
     * <p>
     * Utilizado para validar a regra de negócio que limita um membro a no
     * máximo 3 projetos simultâneos.
     * </p>
     *
     * @param memberId o identificador do membro
     * @return o número de projetos aos quais o membro está associado
     */
    long countByMemberId(Long memberId);

    /**
     * Remove a associação de um membro específico de um projeto.
     * <p>
     * Utilizado quando um membro é desalocado de um projeto, respeitando
     * a regra de que o projeto deve manter no mínimo 1 membro após a remoção.
     * </p>
     *
     * @param projectId o identificador do projeto
     * @param memberId o identificador do membro a ser removido
     */
    void deleteByProjectIdAndMemberId(Long projectId, Long memberId);
}
