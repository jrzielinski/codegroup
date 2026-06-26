package com.codegroup.api.security.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * DTO utilizado como resposta do processo de login na API. 
 *
 * <p>
 * Após a autenticação bem-sucedida de um usuário, este objeto é retornado
 * contendo o token JWT (JSON Web Token), que deve ser utilizado nas requisições
 * subsequentes no cabeçalho {@code Authorization: Bearer &lt;token&gt;}.
 * </p>
 *
 * <h2>Exemplo de resposta:</h2>
 * <pre>{@code
 * {
 *   "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
 * }
 * }</pre>
 *
 * <p>
 * O token tem tempo de expiração e é assinado digitalmente para garantir integridade.
 * </p>
 *
 * <h2>Boas práticas:</h2>
 * <ul>
 *   <li>Nunca expor o token em logs ou em partes visíveis de resposta para o usuário final.</li>
 *   <li>Utilizar o token em todas as chamadas protegidas da API via cabeçalho Authorization.</li>
 * </ul>
 *
 * @see com.codegroup.api.controller.LoginController
 * @since Setembro, 2023
 */
@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {

	/**
	 * Token JWT de autenticação.
	 */
	private String token;

}