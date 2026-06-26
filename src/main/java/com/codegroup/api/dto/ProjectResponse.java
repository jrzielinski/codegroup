package com.codegroup.api.dto;

import com.codegroup.api.model.Project;
import com.codegroup.api.model.ProjectStatus;
import com.codegroup.api.model.RiskClassification;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * DTO de resposta contendo todas as informações de um projeto.
 * <p>
 * Utilizado como retorno nas operações de consulta e criação de
 * projetos. Inclui a lista de membros associados e a classificação
 * de risco calculada dinamicamente pelo sistema.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see Project
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectResponse {

    /**
     * Identificador único do projeto no banco de dados.
     */
    private Long id;

    /**
     * Nome do projeto.
     */
    private String nome;

    /**
     * Descrição detalhada do projeto.
     */
    private String descricao;

    /**
     * Data de início do projeto no formato ISO (yyyy-MM-dd).
     */
    private LocalDate dataInicio;

    /**
     * Data de término prevista do projeto no formato ISO (yyyy-MM-dd).
     */
    private LocalDate dataFim;

    /**
     * Orçamento total do projeto em reais (R$).
     */
    private BigDecimal orcamento;

    /**
     * Nome do gerente responsável pelo projeto.
     */
    private String gerente;

    /**
     * Status atual do projeto no workflow sequencial.
     * Valores possíveis: PLANEJADO, EM_ANDAMENTO, CONCLUIDO, CANCELADO.
     *
     * @see ProjectStatus
     */
    private ProjectStatus status;

    /**
     * Classificação de risco do projeto calculada dinamicamente.
     * Valores possíveis: BAIXO, MEDIO, ALTO.
     *
     * @see RiskClassification
     */
    private RiskClassification risco;

    /**
     * Lista de membros associados ao projeto.
     * Cada membro contém seus dados copiados do serviço mock externo
     * no momento da associação.
     */
    private List<ProjectMemberResponse> membros;
}
