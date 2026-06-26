package com.codegroup.api.repository;

import com.codegroup.api.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositório JPA para a entidade {@link Project}.
 * <p>
 * Fornece operações CRUD padrão para projetos, além de consultas
 * personalizadas para o cálculo de métricas do portfólio, como
 * o orçamento total dos projetos ativos.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see Project
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    /**
     * Calcula a soma total dos orçamentos dos projetos que estão
     * em andamento ou na fase de planejamento (status ativo).
     * <p>
     * Este método é utilizado pelo relatório de resumo do portfólio
     * para fornecer o valor total de investimento em projetos ativos.
     * </p>
     *
     * @return um {@link Optional} contendo a soma dos orçamentos dos
     *         projetos ativos, ou {@link Optional#empty()} se não houver
     *         projetos ativos
     */
    @Query("SELECT COALESCE(SUM(p.orcamento), 0) FROM Project p WHERE p.status IN ('PLANEJADO', 'EM_ANDAMENTO')")
    Optional<java.math.BigDecimal> sumActiveBudget();
}
