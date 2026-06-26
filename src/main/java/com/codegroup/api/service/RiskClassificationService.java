package com.codegroup.api.service;

import com.codegroup.api.model.RiskClassification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Serviço responsável pela classificação dinâmica de risco dos projetos.
 * <p>
 * A classificação de risco é calculada com base em dois fatores principais:
 * o valor do orçamento do projeto e sua duração (período entre a data de
 * início e a data de término). A regra de negócio segue os seguintes critérios:
 * </p>
 *
 * <ul>
 *   <li><b>ALTO</b> — orçamento superior a R$ 1.000.000,00 OU duração superior a 12 meses</li>
 *   <li><b>BAIXO</b> — orçamento inferior a R$ 100.000,00 E duração inferior a 6 meses</li>
 *   <li><b>MEDIO</b> — todos os demais casos</li>
 * </ul>
 *
 * <p>
 * Esta classificação é calculada no momento da criação ou atualização do
 * projeto e armazenada na entidade {@link com.codegroup.api.model.Project}
 * para consultas rápidas e relatórios.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see RiskClassification
 * @see com.codegroup.api.model.Project
 */
@Service
public class RiskClassificationService {

    /** Valor mínimo do orçamento para considerar risco alto: R$ 1.000.000,00 */
    private static final BigDecimal ORCAMENTO_ALTO_RISCO = new BigDecimal("1000000");

    /** Valor máximo do orçamento para considerar risco baixo: R$ 100.000,00 */
    private static final BigDecimal ORCAMENTO_BAIXO_RISCO = new BigDecimal("100000");

    /** Duração máxima em meses para considerar risco baixo: 6 meses */
    private static final long DURACAO_BAIXO_RISCO_MESES = 6;

    /** Duração mínima em meses para considerar risco alto: 12 meses */
    private static final long DURACAO_ALTO_RISCO_MESES = 12;

    /**
     * Classifica o risco de um projeto com base no orçamento e na duração.
     * <p>
     * O cálculo considera:
     * <ol>
     *   <li>Se orçamento > R$ 1.000.000,00 OU duração > 12 meses → {@link RiskClassification#ALTO}</li>
     *   <li>Se orçamento < R$ 100.000,00 E duração < 6 meses → {@link RiskClassification#BAIXO}</li>
     *   <li>Demais casos → {@link RiskClassification#MEDIO}</li>
     * </ol>
     * </p>
     *
     * @param orcamento o orçamento total do projeto em reais
     * @param dataInicio a data de início do projeto
     * @param dataFim a data de término prevista do projeto
     * @return a classificação de risco calculada ({@link RiskClassification#BAIXO},
     *         {@link RiskClassification#MEDIO} ou {@link RiskClassification#ALTO})
     */
    public RiskClassification classify(BigDecimal orcamento, LocalDate dataInicio, LocalDate dataFim) {
        long duracaoMeses = ChronoUnit.MONTHS.between(dataInicio, dataFim);

        if (orcamento.compareTo(ORCAMENTO_ALTO_RISCO) > 0 || duracaoMeses > DURACAO_ALTO_RISCO_MESES) {
            return RiskClassification.ALTO;
        }

        if (orcamento.compareTo(ORCAMENTO_BAIXO_RISCO) < 0 && duracaoMeses < DURACAO_BAIXO_RISCO_MESES) {
            return RiskClassification.BAIXO;
        }

        return RiskClassification.MEDIO;
    }
}
