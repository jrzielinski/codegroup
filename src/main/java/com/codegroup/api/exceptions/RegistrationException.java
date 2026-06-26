package com.codegroup.api.exceptions;

import lombok.Getter;

/**
 * Exceção personalizada lançada durante falhas no processo de registro de usuário.
 *
 * <p>
 * Essa exceção é utilizada para encapsular erros de negócio relacionados ao cadastro
 * de novos usuários na API. , como e-mail ou nome de usuário já existente.
 * </p>
 *
 * <p>
 * Pode ser capturada de forma específica via {@code @ControllerAdvice} para fornecer
 * mensagens amigáveis ao cliente da API.
 * </p>
 *
 * <h2>Exemplo de uso:</h2>
 * <pre>{@code
 * if (usuarioRepository.existsByEmail(email)) {
 *     throw new RegistrationException("E-mail já cadastrado");
 * }
 * }</pre>
 *
 * <h2>Exemplo de resposta HTTP gerada:</h2>
 * <pre>{@code
 * {
 *   "message": "E-mail já cadastrado",
 *   "status": "BAD_REQUEST",
 *   "time": "2023-09-18T15:22:17.031"
 * }
 * }</pre>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@Getter
public class RegistrationException extends RuntimeException {

    /**
     * Mensagem descritiva da causa do erro de registro.
     */
    private final String errorMessage;

    /**
     * Construtor que recebe a mensagem de erro para exibição.
     *
     * @param errorMessage mensagem descritiva da falha no registro
     */
    public RegistrationException(String errorMessage) {
        super(errorMessage);
        this.errorMessage = errorMessage;
    }
}