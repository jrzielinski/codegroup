package com.codegroup.api.security.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * DTO utilizado para requisições de registro de novos usuários na API. 
 *
 * <p>
 * Essa classe representa o payload enviado para o endpoint {@code /register},
 * contendo os dados necessários para criar uma nova conta de usuário.
 * </p>
 *
 * <p>
 * Todos os campos são obrigatórios e validados com anotações do Bean Validation,
 * permitindo retorno de mensagens internacionalizadas definidas em arquivos de propriedades.
 * </p>
 *
 * <h2>Campos esperados:</h2>
 * <ul>
 *   <li><strong>name</strong> – nome completo do usuário</li>
 *   <li><strong>email</strong> – endereço de e-mail (válido e não vazio)</li>
 *   <li><strong>username</strong> – nome de login exclusivo</li>
 *   <li><strong>password</strong> – senha escolhida pelo usuário</li>
 * </ul>
 *
 * <h2>Exemplo de JSON enviado:</h2>
 * <pre>{@code
 * {
 *   "name": "Maria Souza",
 *   "email": "maria@example.com",
 *   "username": "marias",
 *   "password": "senhaSegura123"
 * }
 * }</pre>
 *
 * <h2>Validações aplicadas:</h2>
 * <ul>
 *   <li>{@code @NotEmpty} – impede valores nulos ou vazios em todos os campos</li>
 *   <li>{@code @Email} – valida o formato correto do e-mail</li>
 * </ul>
 *
 * <p><strong>⚠ Importante:</strong> A senha não deve ser logada ou exposta em respostas públicas. O uso de {@code @ToString} deve ser controlado com cuidado.</p>
 *
 * @see com.codegroup.api.controller.RegistrationController
 * @since Setembro, 2023
 */
@Getter
@Setter
@ToString
@NoArgsConstructor
public class RegistrationRequest {

	/**
	 * Nome completo do usuário a ser registrado.
	 */
	@NotEmpty(message = "{registration_name_not_empty}")
	private String name;

	/**
	 * E-mail válido e obrigatório.
	 */
	@Email(message = "{registration_email_is_not_valid}")
	@NotEmpty(message = "{registration_email_not_empty}")
	private String email;

	/**
	 * Nome de usuário desejado (login).
	 */
	@NotEmpty(message = "{registration_username_not_empty}")
	private String username;

	/**
	 * Senha escolhida pelo usuário.
	 */
	@NotEmpty(message = "{registration_password_not_empty}")
	private String password;

}