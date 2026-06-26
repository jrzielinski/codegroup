package com.codegroup.api.security.dto;

import com.codegroup.api.model.UserRole;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO que representa os dados de um usuário autenticado no sistema. 
 *
 * <p>
 * Essa classe é utilizada para transportar informações relevantes do usuário
 * após a autenticação ou durante o processamento de segurança interna, sem expor
 * a entidade {@link com.codegroup.api.model.User} diretamente.
 * </p>
 *
 * <p>
 * Pode ser utilizada como parte da implementação de {@code UserDetails} ou
 * como objeto auxiliar no {@code SecurityContext}, payloads de resposta ou logs.
 * </p>
 *
 * <h2>Campos disponíveis:</h2>
 * <ul>
 *     <li><strong>name</strong>: nome completo do usuário</li>
 *     <li><strong>username</strong>: nome de login do usuário</li>
 *     <li><strong>password</strong>: senha criptografada (evitar exposição)</li>
 *     <li><strong>userRole</strong>: papel de acesso do usuário (ADMIN, USER...)</li>
 * </ul>
 *
 * <h2>Exemplo de uso:</h2>
 * <pre>{@code
 * AuthenticatedUserDto userDto = new AuthenticatedUserDto();
 * userDto.setUsername("admin");
 * userDto.setUserRole(UserRole.ADMIN);
 * }</pre>
 *
 * <p><strong>⚠ Atenção:</strong> Por conter a senha, este DTO não deve ser exposto diretamente em respostas públicas.</p>
 *
 * @see com.codegroup.api.model.User
 * @see com.codegroup.api.model.UserRole
 * @since Setembro, 2023
 */
@Getter
@Setter
@NoArgsConstructor
public class AuthenticatedUserDto {

	/**
	 * Nome completo do usuário.
	 */
	private String name;

	/**
	 * Nome de login do usuário.
	 */
	private String username;

	/**
	 * Senha criptografada do usuário.
	 *
	 * <p>
	 * Por segurança, evite incluir este campo em logs ou respostas públicas.
	 * </p>
	 */
	private String password;

	/**
	 * Papel do usuário no sistema (ex: USER, ADMIN).
	 */
	private UserRole userRole;
}