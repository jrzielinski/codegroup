package com.codegroup.api.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade JPA que representa um projeto no portfólio de investimentos.
 * <p>
 * Um projeto é a unidade central do sistema de gerenciamento de portfólio.
 * Cada projeto possui informações como nome, descrição, cronograma (datas de
 * início e término), orçamento, gerente responsável, status atual e classificação
 * de risco. Um projeto pode ter múltiplos membros associados a ele.
 * </p>
 *
 * <p><b>Regras de negócio associadas:</b></p>
 * <ul>
 *   <li>O status segue um workflow sequencial fixo ({@link ProjectStatus})</li>
 *   <li>A classificação de risco é calculada dinamicamente ({@link RiskClassification})</li>
 *   <li>Um projeto deve ter no mínimo 1 e no máximo 10 membros</li>
 *   <li>Um membro pode estar associado a no máximo 3 projetos simultaneamente</li>
 *   <li>Não pode haver membros duplicados no mesmo projeto</li>
 * </ul>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see ProjectStatus
 * @see RiskClassification
 * @see ProjectMember
 */
@Entity
@Table(name = "projetos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Project {

    /**
     * Identificador único do projeto. Gerado automaticamente pelo banco de dados
     * utilizando a estratégia de auto-incremento (IDENTITY).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome do projeto. Deve ser um identificador curto e descritivo
     * para facilitar a identificação no portfólio.
     */
    private String nome;

    /**
     * Descrição detalhada do projeto. Campo opcional que pode conter
     * informações sobre o escopo, objetivos e entregas previstas.
     */
    private String descricao;

    /**
     * Data de início do projeto. Define o marco inicial do cronograma
     * e é utilizada, juntamente com a data de término, para calcular
     * a duração total do projeto e influenciar a classificação de risco.
     */
    private LocalDate dataInicio;

    /**
     * Data de término prevista do projeto. Define o prazo final para
     * conclusão das entregas. Projetos com duração superior a 12 meses
     * são classificados como alto risco.
     */
    private LocalDate dataFim;

    /**
     * Orçamento total do projeto em reais (R$). Valor monetário que
     * influencia diretamente a classificação de risco: orçamentos
     * acima de R$ 1.000.000,00 são considerados alto risco.
     */
    private BigDecimal orcamento;

    /**
     * Nome do gerente responsável pelo projeto. Representa a pessoa
     * que lidera a equipe e responde pelas entregas e resultados.
     */
    private String gerente;

    /**
     * Status atual do projeto no workflow. Controla o ciclo de vida
     * do projeto através das transições: PLANEJADO → EM_ANDAMENTO →
     * CONCLUIDO, com possibilidade de CANCELADO a partir de qualquer
     * estado ativo.
     */
    @Enumerated(EnumType.STRING)
    private ProjectStatus status;

    /**
     * Classificação de risco do projeto (BAIXO, MEDIO ou ALTO).
     * Calculada dinamicamente pelo {@link com.codegroup.api.service.RiskClassificationService}
     * com base no orçamento e na duração do projeto. É armazenada no banco
     * para consultas rápidas e relatórios.
     */
    @Enumerated(EnumType.STRING)
    private RiskClassification risco;

    /**
     * Lista de membros associados ao projeto. Representa a equipe alocada
     * para execução do projeto. A associação é gerenciada com cascade total
     * (persist, merge, remove, refresh, detach) e remoção de órfãos, garantindo
     * que a remoção de um membro da lista seja refletida no banco de dados.
     * <p>
     * Regras:
     * <ul>
     *   <li>Mínimo de 1 membro por projeto</li>
     *   <li>Máximo de 10 membros por projeto</li>
     *   <li>Não pode haver membros duplicados (mesmo memberId)</li>
     * </ul>
     * </p>
     */
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ProjectMember> membros = new ArrayList<>();
}
