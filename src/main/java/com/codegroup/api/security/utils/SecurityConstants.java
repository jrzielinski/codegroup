package com.codegroup.api.security.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * Classe utilitária que centraliza constantes e métodos de segurança da API.
 *
 * <p>
 * Esta classe define parâmetros globais usados em autenticação com JWT, como prefixos de token,
 * chave secreta, tempo de expiração e endpoints públicos. Também fornece utilitários
 * para acessar o contexto de autenticação atual.
 * </p>
 *
 * <p>
 * A classe é final, com construtor privado, para impedir instanciação e extensão.
 * </p>
 *
 * <h2>Exemplo de uso:</h2>
 * <pre>{@code
 * String token = SecurityConstants.TOKEN_PREFIX + jwt;
 *
 * if (request.getRequestURI().equals(SecurityConstants.LOGIN_REQUEST_URI)) {
 *     // lógica especial para login
 * }
 * }</pre>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
public class SecurityConstants {

	/**
	 * Tempo de expiração padrão para tokens JWT: 1 dia (em milissegundos).
	 */
	public static final long EXPIRATION_TIME = 24 * 60 * 60 * 1000;

	/**
	 * Chave secreta utilizada na assinatura e verificação de tokens JWT.
	 * <p><strong>Atenção:</strong> nunca versionar esta chave em repositórios públicos.</p>
	 */
	public static final String SECRET_KEY = "mySecretKey";

	/**
	 * Nome do emissor do token JWT. Pode ser personalizado para representar a aplicação ou domínio.
	 */
	public static final String ISSUER = "www.boilerplate.design";

	/**
	 * Prefixo padrão para tokens JWT (ex: "Bearer ").
	 * Utilizado ao gerar ou analisar tokens no cabeçalho Authorization.
	 */
	public static final String TOKEN_PREFIX = "Bearer ";

	/**
	 * Nome do cabeçalho HTTP que contém o token JWT.
	 * <p>Exemplo: <code>Authorization: Bearer eyJhbGciOiJIUzI1...</code></p>
	 */
	public static final String HEADER_STRING = "Authorization";

	/**
	 * URI do endpoint público de login.
	 */
	public static final String LOGIN_REQUEST_URI = "/login";

	/**
	 * URI do endpoint público de registro.
	 */
	public static final String REGISTRATION_REQUEST_URI = "/register";

	/**
	 * Construtor privado para evitar instanciação da classe utilitária.
	 *
	 * @throws UnsupportedOperationException ao tentar instanciar
	 */
	private SecurityConstants() {
		throw new UnsupportedOperationException();
	}

	/**
	 * Obtém o nome de usuário autenticado atualmente no {@link SecurityContextHolder}.
	 *
	 * <p>
	 * Este método deve ser utilizado apenas em contextos onde o usuário está autenticado
	 * e o {@link Authentication} está presente no contexto.
	 * </p>
	 *
	 * @return nome de login do usuário autenticado
	 * @throws ClassCastException se o principal não for uma instância de {@link UserDetails}
	 * @throws NullPointerException se não houver autenticação no contexto
	 */
	public static String getAuthenticatedUsername() {
		final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		final UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		return userDetails.getUsername();
	}
}