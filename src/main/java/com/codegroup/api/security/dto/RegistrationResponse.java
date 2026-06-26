package com.codegroup.api.security.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO utilizado como resposta do processo de registro de novos usuários na API. 
 *
 * <p>
 * Essa classe encapsula uma mensagem simples que indica o resultado da operação
 * de cadastro, geralmente confirmando o sucesso da criação do usuário.
 * </p>
 *
 * <h2>Exemplo de resposta:</h2>
 * <pre>{@code
 * {
 *   "message": "Usuário registrado com sucesso!"
 * }
 * }</pre>
 *
 * <p>
 * Pode ser expandida no futuro para incluir informações adicionais como ID do usuário,
 * data de criação, username retornado, entre outros.
 * </p>
 *
 * @see com.codegroup.api.controller.RegistrationController
 * @since Setembro, 2023
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationResponse {

	/**
	 * Mensagem de retorno após tentativa de registro.
	 */
	private String message;

}