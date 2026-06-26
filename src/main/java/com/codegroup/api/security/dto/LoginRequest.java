package com.codegroup.api.security.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO utilizado para realizar requisições de login na API. 
 *
 * <p>
 * Esta classe representa a estrutura de entrada de dados enviada pelo cliente
 * para autenticação no endpoint {@code /login}. Ela contém as credenciais mínimas
 * exigidas: {@code username} e {@code password}.
 * </p>
 *
 * <p>
 * Os campos são validados com anotações do Bean Validation, garantindo que
 * valores vazios sejam rejeitados com mensagens internacionalizadas.
 * </p>
 *
 * <h2>Exemplo de JSON enviado:</h2>
 * <pre>{@code
 * {
 *   "username": "admin",
 *   "password": "123456"
 * }
 * }</pre>
 *
 * <h2>Validações aplicadas:</h2>
 * <ul>
 *   <li><strong>@NotEmpty</strong> – impede envio de campos nulos ou em branco</li>
 * </ul>
 *
 * <h2>Mensagens de validação:</h2>
 * <ul>
 *   <li>{@code {login_username_not_empty}} – definida no arquivo de mensagens da aplicação</li>
 *   <li>{@code {login_password_not_empty}} – idem</li>
 * </ul>
 *
 * @see com.codegroup.api.controller.LoginController
 * @since Setembro, 2023
 */
@Getter
@Setter
@NoArgsConstructor
public class LoginRequest {

	/**
	 * Nome de login do usuário.
	 *
	 * <p>Obrigatório. Validação configurada para impedir valor vazio ou nulo.</p>
	 */
	@NotEmpty(message = "{login_username_not_empty}")
	private String username;

	/**
	 * Senha do usuário (em texto plano, que será validada e criptografada no backend).
	 *
	 * <p>Obrigatório. Validação configurada para impedir valor vazio ou nulo.</p>
	 */
	@NotEmpty(message = "{login_password_not_empty}")
	private String password;

}