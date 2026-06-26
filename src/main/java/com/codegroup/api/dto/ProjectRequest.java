package com.codegroup.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO de requisição para criação e atualização de projetos.
 * <p>
 * Contém todos os campos necessários para cadastrar um novo projeto
 * no portfólio ou alterar suas informações. Os dados fornecidos são
 * validados automaticamente pelas anotações Bean Validation.
 * </p>
 *
 * <p><b>Campos obrigatórios:</b> nome, dataInicio, dataFim, orcamento, gerente, status</p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see com.codegroup.api.controller.ProjectController
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectRequest {

    /**
     * Nome do projeto. Deve ser um identificador curto e único
     * para facilitar a identificação no portfólio. Campo obrigatório.
     */
    @NotBlank(message = "{validation.project.nome.notblank}")
    private String nome;

    /**
     * Descrição detalhada do projeto. Campo opcional que pode conter
     * informações sobre escopo, objetivos e entregas previstas.
     */
    private String descricao;

    /**
     * Data de início do projeto. Define o marco inicial do cronograma
     * e é utilizada para calcular a duração total do projeto.
     * Campo obrigatório. A data deve ser anterior a dataFim.
     */
    @NotNull(message = "{validation.project.dtainicio.notnull}")
    private LocalDate dataInicio;

    /**
     * Data de término prevista do projeto. Define o prazo final para
     * conclusão das entregas. Campo obrigatório. Deve ser posterior
     * a dataInicio.
     */
    @NotNull(message = "{validation.project.dtafim.notnull}")
    private LocalDate dataFim;

    /**
     * Orçamento total do projeto em reais (R$). Campo obrigatório.
     * Deve ser um valor positivo. Valores acima de R$ 1.000.000,00
     * resultam em classificação de alto risco.
     */
    @NotNull(message = "{validation.project.orcamento.notnull}")
    @Positive(message = "{validation.project.orcamento.positive}")
    private BigDecimal orcamento;

    /**
     * Nome do gerente responsável pelo projeto. Representa a pessoa
     * que lidera a equipe e responde pelas entregas. Campo obrigatório.
     */
    @NotBlank(message = "{validation.project.gerente.notblank}")
    private String gerente;

    /**
     * Status inicial do projeto. Define a posição do projeto no workflow.
     * Para novos projetos, o status deve ser {@code PLANEJADO}.
     * Campo obrigatório.
     */
    @NotBlank(message = "{validation.project.status.notblank}")
    private String status;
}
