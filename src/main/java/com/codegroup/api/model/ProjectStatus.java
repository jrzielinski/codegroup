package com.codegroup.api.model;

/**
 * Enumeração que representa os possíveis estados de um projeto no sistema.
 * <p>
 * Define o workflow de ciclo de vida do projeto, onde as transições seguem
 * uma ordem sequencial obrigatória: {@link #PLANEJADO} → {@link #EM_ANDAMENTO}
 * → {@link #CONCLUIDO}. O estado {@link #CANCELADO} pode ser atingido a partir
 * de qualquer estado ativo, representando a interrupção do projeto.
 * </p>
 *
 * <p><b>Regras de transição:</b></p>
 * <ul>
 *   <li>PLANEJADO → EM_ANDAMENTO (início da execução)</li>
 *   <li>EM_ANDAMENTO → CONCLUIDO (finalização bem-sucedida)</li>
 *   <li>Qualquer estado ativo → CANCELADO (interrupção)</li>
 * </ul>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see Project
 */
public enum ProjectStatus {

    /**
     * Projeto em fase de planejamento inicial. É o estado padrão
     * atribuído a novos projetos. Representa a etapa de definição
     * de escopo, cronograma e orçamento antes do início da execução.
     */
    PLANEJADO,

    /**
     * Projeto em execução ativa. Este estado indica que as atividades
     * do projeto estão sendo realizadas conforme o cronograma estabelecido.
     * Só pode ser atingido a partir do estado {@link #PLANEJADO}.
     */
    EM_ANDAMENTO,

    /**
     * Projeto concluído com sucesso. Este é o estado final do ciclo
     * de vida normal do projeto. Só pode ser atingido a partir do
     * estado {@link #EM_ANDAMENTO}, indicando que todas as entregas
     * foram realizadas.
     */
    CONCLUIDO,

    /**
     * Projeto cancelado. Representa a interrupção do projeto antes
     * de sua conclusão normal. Pode ser atingido a partir de qualquer
     * estado ativo ({@link #PLANEJADO}, {@link #EM_ANDAMENTO}).
     * Uma vez cancelado, o projeto não pode retornar a outro estado.
     */
    CANCELADO
}
