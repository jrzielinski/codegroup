package com.codegroup.api.security.service;

import com.codegroup.api.model.UserRole;
import com.codegroup.api.security.dto.AuthenticatedUserDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Objects;

/**
 * Implementação do {@link UserDetailsService} responsável por autenticar usuários na API. 
 *
 * <p>
 * Esta classe é utilizada pelo Spring Security para carregar os dados do usuário com base no nome de login (username)
 * durante o processo de autenticação. Os dados retornados são encapsulados em uma instância de {@link User},
 * que representa o usuário autenticado no contexto de segurança.
 * </p>
 *
 * <h2>Responsabilidades:</h2>
 * <ul>
 *   <li>Buscar os dados do usuário via {@link UserService}</li>
 *   <li>Validar existência do usuário e lançar {@link UsernameNotFoundException} se não encontrado</li>
 *   <li>Converter o {@link AuthenticatedUserDto} em {@link UserDetails} com perfil (role)</li>
 * </ul>
 *
 * <h2>Exemplo de integração:</h2>
 * <pre>{@code
 * @Autowired
 * private AuthenticationManager authenticationManager;
 *
 * authenticationManager.authenticate(
 *     new UsernamePasswordAuthenticationToken(username, password)
 * );
 * }</pre>
 *
 * @see org.springframework.security.core.userdetails.UserDetailsService
 * @see com.codegroup.api.security.dto.AuthenticatedUserDto
 * @see com.codegroup.api.model.UserRole
 * @since Setembro, 2023
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

	/**
	 * Mensagem padrão utilizada para autenticação inválida.
	 */
	private static final String USERNAME_OR_PASSWORD_INVALID = "Invalid username or password.";

	/**
	 * Serviço de acesso aos dados de usuário autenticado.
	 */
	private final UserService userService;

	/**
	 * Carrega os detalhes do usuário com base no nome informado.
	 *
	 * <p>
	 * Este método é automaticamente chamado pelo Spring Security durante o login.
	 * </p>
	 *
	 * @param username nome de login do usuário
	 * @return objeto {@link UserDetails} contendo username, senha criptografada e autoridade
	 * @throws UsernameNotFoundException se o usuário não for encontrado
	 */
	@Override
	public UserDetails loadUserByUsername(String username) {

		final AuthenticatedUserDto authenticatedUser = userService.findAuthenticatedUserByUsername(username);

		if (Objects.isNull(authenticatedUser)) {
			throw new UsernameNotFoundException(USERNAME_OR_PASSWORD_INVALID);
		}

		final String authenticatedUsername = authenticatedUser.getUsername();
		final String authenticatedPassword = authenticatedUser.getPassword();
		final UserRole userRole = authenticatedUser.getUserRole();
		final SimpleGrantedAuthority grantedAuthority = new SimpleGrantedAuthority(userRole.name());

		return new User(authenticatedUsername, authenticatedPassword, Collections.singletonList(grantedAuthority));
	}
}