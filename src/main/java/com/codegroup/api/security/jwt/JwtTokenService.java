package com.codegroup.api.security.jwt;

import com.codegroup.api.security.mapper.UserMapper;
import com.codegroup.api.security.service.UserService;
import com.codegroup.api.model.User;
import com.codegroup.api.security.dto.AuthenticatedUserDto;
import com.codegroup.api.security.dto.LoginRequest;
import com.codegroup.api.security.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável por autenticar usuários e gerar tokens JWT na API. 
 *
 * <p>
 * Esta classe atua como orquestradora do processo de login: valida as credenciais
 * recebidas, carrega os dados do usuário e retorna um token de acesso em caso de sucesso.
 * </p>
 *
 * <p>
 * Utiliza os seguintes componentes:
 * </p>
 * <ul>
 *   <li>{@link AuthenticationManager} – para validar as credenciais via Spring Security</li>
 *   <li>{@link UserService} – para buscar os dados do usuário autenticado</li>
 *   <li>{@link JwtTokenManager} – para gerar o token JWT</li>
 *   <li>{@link UserMapper} – para converter DTOs em entidades persistentes</li>
 * </ul>
 *
 * <h2>Exemplo de uso (LoginController):</h2>
 * <pre>{@code
 * @PostMapping("/login")
 * public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
 *     return ResponseEntity.ok(jwtTokenService.getLoginResponse(request));
 * }
 * }</pre>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class JwtTokenService {

	/**
	 * Serviço de domínio responsável por buscar e expor os dados do usuário autenticado.
	 */
	private final UserService userService;

	/**
	 * Gerenciador responsável por criar, assinar e validar tokens JWT.
	 */
	private final JwtTokenManager jwtTokenManager;

	/**
	 * Componente do Spring Security responsável por autenticar as credenciais fornecidas.
	 */
	private final AuthenticationManager authenticationManager;

	/**
	 * Executa o processo de autenticação e retorna um {@link LoginResponse} com o token JWT.
	 *
	 * <p>
	 * Valida as credenciais via {@link AuthenticationManager}, recupera os dados do usuário,
	 * converte o DTO em entidade e gera o token JWT com base no usuário autenticado.
	 * </p>
	 *
	 * @param loginRequest objeto contendo o nome de usuário e a senha
	 * @return {@link LoginResponse} com token JWT válido
	 * @throws org.springframework.security.authentication.BadCredentialsException se as credenciais forem inválidas
	 */
	public LoginResponse getLoginResponse(LoginRequest loginRequest) {

		final String username = loginRequest.getUsername();
		final String password = loginRequest.getPassword();

		final UsernamePasswordAuthenticationToken authToken =
				new UsernamePasswordAuthenticationToken(username, password);

		authenticationManager.authenticate(authToken);

		final AuthenticatedUserDto authenticatedUserDto =
				userService.findAuthenticatedUserByUsername(username);

		final User user = UserMapper.INSTANCE.convertToUser(authenticatedUserDto);
		final String token = jwtTokenManager.generateToken(user);

		log.info("{} has successfully logged in!", user.getUsername());

		return new LoginResponse(token);
	}
}