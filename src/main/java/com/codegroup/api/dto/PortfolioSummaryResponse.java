package com.codegroup.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO de resposta contendo o resumo do portfólio de projetos.
 * <p>
 * Fornece uma visão consolidada do portfólio com métricas agregadas:
 * total de projetos por status, total de projetos em risco alto e
 * valor total investido em projetos ativos. Utilizado pelo endpoint
 * {@code GET /api/portfolio/resumo}.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see com.codegroup.api.controller.PortfolioController
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioSummaryResponse {

    /**
     * Número total de projetos no portfólio, independentemente do status.
     */
    private long totalProjetos;

    /**
     * Número de projetos atualmente em fase de planejamento.
     */
    private long planejados;

    /**
     * Número de projetos atualmente em execução (em andamento).
     */
    private long emAndamento;

    /**
     * Número de projetos concluídos com sucesso.
     */
    private long concluidos;

    /**
     * Número de projetos cancelados.
     */
    private long cancelados;

    /**
     * Número de projetos ativos classificados como alto risco.
     */
    private long totalAltoRisco;

    /**
     * Valor total do orçamento de todos os projetos ativos
     * (planejados + em andamento) em reais (R$).
     */
    private BigDecimal orcamentoTotalAtivos;
}
