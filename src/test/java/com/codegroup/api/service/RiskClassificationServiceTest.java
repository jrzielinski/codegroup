package com.codegroup.api.service;

import com.codegroup.api.model.RiskClassification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para o serviço de classificação de risco {@link RiskClassificationService}.
 * <p>
 * Verifica todas as combinações possíveis de classificação de risco com
 * base no orçamento e duração do projeto:
 * <ul>
 *   <li>Alto risco (orçamento > R$ 1.000.000 OU duração > 12 meses)</li>
 *   <li>Baixo risco (orçamento < R$ 100.000 E duração < 6 meses)</li>
 *   <li>Médio risco (demais combinações)</li>
 * </ul>
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see RiskClassificationService
 * @see RiskClassification
 */
class RiskClassificationServiceTest {

    /** Serviço de classificação de risco sendo testado. */
    private RiskClassificationService service;

    /**
     * Inicializa o serviço antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        service = new RiskClassificationService();
    }

    /**
     * Testa classificação como {@link RiskClassification#ALTO} quando
     * o orçamento ultrapassa R$ 1.000.000, mesmo com duração curta.
     */
    @Test
    @DisplayName("Orçamento acima de 1M deve retornar ALTO")
    void testOrcAcima1M_DeveSerAlto() {
        RiskClassification result = service.classify(
                new BigDecimal("1500000"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 3, 31));

        assertEquals(RiskClassification.ALTO, result);
    }

    /**
     * Testa classificação como {@link RiskClassification#ALTO} quando
     * a duração ultrapassa 12 meses, mesmo com orçamento baixo.
     */
    @Test
    @DisplayName("Duração acima de 12 meses deve retornar ALTO")
    void testDuracaoAcima12M_DeveSerAlto() {
        RiskClassification result = service.classify(
                new BigDecimal("50000"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2027, 6, 1));

        assertEquals(RiskClassification.ALTO, result);
    }

    /**
     * Testa classificação como {@link RiskClassification#BAIXO} quando
     * orçamento é inferior a R$ 100.000 e duração inferior a 6 meses.
     */
    @Test
    @DisplayName("Orçamento abaixo de 100k E duração abaixo de 6 meses deve retornar BAIXO")
    void testOrcAbaixo100kEDuracaoAbaixo6M_DeveSerBaixo() {
        RiskClassification result = service.classify(
                new BigDecimal("50000"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 3, 31));

        assertEquals(RiskClassification.BAIXO, result);
    }

    /**
     * Testa classificação como {@link RiskClassification#MEDIO} quando
     * o orçamento é alto (acima de 1M) mas a duração também é curta
     * (neste caso o ALTO prevalece pela regra de OR).
     * Teste corrigido: orçamento < 1M e duração entre 6-12 meses.
     */
    @Test
    @DisplayName("Orçamento médio e duração média deve retornar MEDIO")
    void testOrcMedioEDuracaoMedia_DeveSerMedio() {
        RiskClassification result = service.classify(
                BigDecimal.valueOf(500000),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 9, 30));

        assertEquals(RiskClassification.MEDIO, result);
    }

    /**
     * Testa classificação como {@link RiskClassification#MEDIO} quando
     * o orçamento é baixo mas a duração é média (acima de 6 meses).
     */
    @Test
    @DisplayName("Orçamento baixo e duração média deve retornar MEDIO")
    void testOrcBaixoEDuracaoMedia_DeveSerMedio() {
        RiskClassification result = service.classify(
                new BigDecimal("50000"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 9, 30));

        assertEquals(RiskClassification.MEDIO, result);
    }

    /**
     * Testa classificação como {@link RiskClassification#MEDIO} quando
     * o orçamento é médio e a duração é curta.
     */
    @Test
    @DisplayName("Orçamento médio e duração curta deve retornar MEDIO")
    void testOrcMedioEDuracaoCurta_DeveSerMedio() {
        RiskClassification result = service.classify(
                BigDecimal.valueOf(500000),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 3, 31));

        assertEquals(RiskClassification.MEDIO, result);
    }
}
