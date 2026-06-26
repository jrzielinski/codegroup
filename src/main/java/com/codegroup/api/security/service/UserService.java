package com.codegroup.api.security.service;

import com.codegroup.api.model.User;
import com.codegroup.api.security.dto.AuthenticatedUserDto;
import com.codegroup.api.security.dto.RegistrationRequest;
import com.codegroup.api.security.dto.RegistrationResponse;

/**
 * Interface que define os contratos do serviço de usuário da API.
 *
 * <p>
 * Esta interface organiza a lógica de negócio relacionada a usuários, incluindo
 * o processo de cadastro, consulta de credenciais e autenticação.
 * Implementações concretas devem fornecer regras de negócio específicas
 * para validação, persistência e conversão de dados.
 * </p>
 *
 * <h2>Responsabilidades típicas:</h2>
 * <ul>
 *   <li>Registrar um novo usuário na plataforma</li>
 *   <li>Buscar dados completos de um usuário por nome de login</li>
 *   <li>Fornecer dados autenticados em formato DTO</li>
 * </ul>
 *
 * <h2>Exemplo de uso em um controller:</h2>
 * <pre>{@code
 * @PostMapping("/register")
 * public ResponseEntity<RegistrationResponse> register(@RequestBody RegistrationRequest request) {
 *     return ResponseEntity.status(HttpStatus.CREATED).body(userService.registration(request));
 * }
 * }</pre>
 *
 * @see com.codegroup.api.model.User
 * @see com.codegroup.api.security.dto.RegistrationRequest
 * @see com.codegroup.api.security.dto.AuthenticatedUserDto
 * @since Setembro, 2023
 */
public interface UserService {

	/**
	 * Busca uma entidade {@link User} com base no nome de login informado.
	 *
	 * @param username nome de login do usuário
	 * @return objeto {@link User} correspondente, ou {@code null} se não encontrado
	 */
	User findByUsername(String username);

	/**
	 * Realiza o processo de cadastro de um novo usuário no sistema.
	 *
	 * <p>
	 * A implementação deve aplicar validações como unicidade de e-mail e nome de login,
	 * e salvar o usuário com senha criptografada.
	 * </p>
	 *
	 * @param registrationRequest dados enviados no formulário de cadastro
	 * @return {@link RegistrationResponse} com mensagem de sucesso
	 */
	RegistrationResponse registration(RegistrationRequest registrationRequest);

	/**
	 * Busca os dados autenticados de um usuário a partir do login (username).
	 *
	 * <p>
	 * O retorno é encapsulado em um {@link AuthenticatedUserDto}, contendo nome, senha
	 * e role para uso na autenticação e geração de token.
	 * </p>
	 *
	 * @param username nome de login
	 * @return DTO com dados autenticáveis do usuário
	 */
	AuthenticatedUserDto findAuthenticatedUserByUsername(String username);
}