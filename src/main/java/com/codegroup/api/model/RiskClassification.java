package com.codegroup.api.model;

/**
 * Enumeração que define a classificação de risco de um projeto no portfólio.
 * <p>
 * A classificação é calculada dinamicamente pelo {@link com.codegroup.api.service.RiskClassificationService}
 * com base em dois fatores: valor do orçamento e duração do projeto (período entre
 * data de início e data de término).
 * </p>
 *
 * <p><b>Critérios de classificação:</b></p>
 * <ul>
 *   <li>{@link #ALTO} — orçamento superior a R$ 1.000.000,00 OU duração superior a 12 meses</li>
 *   <li>{@link #BAIXO} — orçamento inferior a R$ 100.000,00 E duração inferior a 6 meses</li>
 *   <li>{@link #MEDIO} — todos os demais casos que não se enquadram em ALTO nem BAIXO</li>
 * </ul>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see com.codegroup.api.service.RiskClassificationService
 * @see Project
 */
public enum RiskClassification {

    /**
     * Risco baixo: projetos de pequeno porte com orçamento reduzido
     * e curta duração. Caracteriza empreendimentos de baixa complexidade
     * e menor exposição a desvios de cronograma ou orçamento.
     */
    BAIXO,

    /**
     * Risco médio: projetos que não atendem aos critérios para classificação
     * como alto ou baixo risco. Representa a maioria dos projetos corporativos
     * de médio porte, com complexidade moderada.
     */
    MEDIO,

    /**
     * Risco alto: projetos de grande porte com orçamento elevado
     * (acima de R$ 1 milhão) ou prazo extenso (acima de 12 meses).
     * Requer maior acompanhamento gerencial devido à maior exposição
     * a riscos financeiros e operacionais.
     */
    ALTO
}
