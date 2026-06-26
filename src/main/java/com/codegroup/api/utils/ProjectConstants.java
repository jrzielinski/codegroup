package com.codegroup.api.utils;

import java.util.Locale;

/**
 * Classe utilitária que centraliza as constantes do sistema
 * de gerenciamento de portfólio de projetos.
 * <p>
 * Inclui constantes de negócio (limites de membros e projetos) e
 * constantes técnicas (encoding, locale) utilizadas pelas camadas
 * de configuração e internacionalização da aplicação.
 * </p>
 *
 * <p><b>Constantes de negócio:</b></p>
 * <ul>
 *   <li>{@link #MAX_MEMBROS_POR_PROJETO} — Limite máximo de membros por projeto (10)</li>
 *   <li>{@link #MIN_MEMBROS_POR_PROJETO} — Limite mínimo de membros por projeto (1)</li>
 *   <li>{@link #MAX_PROJETOS_POR_MEMBRO} — Limite máximo de projetos por membro (3)</li>
 * </ul>
 *
 * <p><b>Constantes técnicas:</b></p>
 * <ul>
 *   <li>{@link #DEFAULT_ENCODING} — Codificação de caracteres padrão (UTF-8)</li>
 *   <li>{@link #TURKISH_LOCALE} — Locale padrão do sistema (pt-BR)</li>
 * </ul>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see com.codegroup.api.service.ProjectService
 */
public final class ProjectConstants {

    // ========== Constantes de negócio ==========

    /**
     * Número máximo de membros que podem ser associados a um único projeto.
     * Definido conforme regra de negócio do sistema de portfólio.
     */
    public static final int MAX_MEMBROS_POR_PROJETO = 10;

    /**
     * Número mínimo de membros que um projeto deve ter para ser válido.
     * Projetos não podem existir sem ao menos um membro associado.
     */
    public static final int MIN_MEMBROS_POR_PROJETO = 1;

    /**
     * Número máximo de projetos aos quais um mesmo membro pode estar associado.
     * Evita sobrecarga de um membro em múltiplos projetos simultaneamente.
     */
    public static final int MAX_PROJETOS_POR_MEMBRO = 3;

    // ========== Constantes técnicas (boilerplate) ==========

    /**
     * Codificação de caracteres padrão utilizada em todo o sistema.
     * Definida como UTF-8 para suporte completo a internacionalização.
     */
    public static final String DEFAULT_ENCODING = "UTF-8";

    /**
     * Locale padrão do sistema configurado para português do Brasil (pt-BR).
     * Utilizado pelas camadas de internacionalização e formatação.
     */
    public static final Locale TURKISH_LOCALE = new Locale.Builder().setLanguage("pt").setRegion("BR").build();

    /**
     * Construtor privado para evitar instanciação da classe utilitária.
     */
    private ProjectConstants() {
        throw new UnsupportedOperationException("Classe utilitária não pode ser instanciada");
    }
}
