package com.codegroup.api.security.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.codegroup.api.model.User;
import com.codegroup.api.model.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * Componente responsável por gerar, validar e decodificar tokens JWT na API. 
 *
 * <p>
 * Este gerenciador centraliza toda a lógica de manipulação de tokens, incluindo:
 * criação segura de tokens com dados do usuário, extração de informações (como o username)
 * e validação de integridade, expiração e assinatura.
 * </p>
 *
 * <p>
 * Utiliza a biblioteca <strong>java-jwt</strong> da Auth0 e os dados de configuração são
 * extraídos da classe {@link JwtProperties}, com suporte a chave secreta, emissor e tempo de expiração.
 * </p>
 *
 * <h2>Principais funcionalidades:</h2>
 * <ul>
 *   <li>Gerar token com {@code subject}, {@code role}, {@code issuer} e {@code expiration}</li>
 *   <li>Validar integridade, assinatura e expiração</li>
 *   <li>Extrair o nome de usuário (subject) e data de expiração</li>
 * </ul>
 *
 * <h2>Importante:</h2>
 * <ul>
 *   <li>Os tokens são assinados com HMAC-SHA256 utilizando uma chave secreta definida via `application.yml`</li>
 *   <li>O campo "role" é incluído como claim adicional no token</li>
 * </ul>
 *
 * @see JwtProperties
 * @since Setembro, 2023
 */
@Component
@RequiredArgsConstructor
public class JwtTokenManager {

	/**
	 * Propriedades externas de configuração do JWT (issuer, secret, expiration).
	 */
	private final JwtProperties jwtProperties;

	/**
	 * Gera um token JWT com base nos dados do usuário autenticado.
	 *
	 * @param user objeto {@link User} contendo nome de usuário e perfil
	 * @return string contendo o token JWT assinado
	 */
	public String generateToken(User user) {

		final String username = user.getUsername();
		final UserRole userRole = user.getUserRole();

		//@formatter:off
		return JWT.create()
				.withSubject(username)
				.withIssuer(jwtProperties.getIssuer())
				.withClaim("role", userRole.name())
				.withIssuedAt(new Date())
				.withExpiresAt(new Date(System.currentTimeMillis() + jwtProperties.getExpirationMinute() * 60 * 1000))
				.sign(Algorithm.HMAC256(jwtProperties.getSecretKey().getBytes()));
		//@formatter:on
	}

	/**
	 * Extrai o {@code subject} (nome de usuário) de um token JWT.
	 *
	 * @param token token JWT recebido na requisição
	 * @return nome de usuário presente no token
	 */
	public String getUsernameFromToken(String token) {
		final DecodedJWT decodedJWT = getDecodedJWT(token);
		return decodedJWT.getSubject();
	}

	/**
	 * Valida o token comparando o usuário autenticado com o contido no token
	 * e verificando a expiração.
	 *
	 * @param token token JWT a ser validado
	 * @param authenticatedUsername nome de usuário autenticado no contexto
	 * @return {@code true} se o token for válido e não expirado
	 */
	public boolean validateToken(String token, String authenticatedUsername) {
		final String usernameFromToken = getUsernameFromToken(token);
		final boolean equalsUsername = usernameFromToken.equals(authenticatedUsername);
		final boolean tokenExpired = isTokenExpired(token);
		return equalsUsername && !tokenExpired;
	}

	/**
	 * Verifica se o token já expirou.
	 *
	 * @param token token JWT
	 * @return {@code true} se a data de expiração for anterior ao momento atual
	 */
	private boolean isTokenExpired(String token) {
		final Date expirationDateFromToken = getExpirationDateFromToken(token);
		return expirationDateFromToken.before(new Date());
	}

	/**
	 * Extrai a data de expiração do token.
	 *
	 * @param token token JWT
	 * @return {@link Date} de expiração do token
	 */
	private Date getExpirationDateFromToken(String token) {
		final DecodedJWT decodedJWT = getDecodedJWT(token);
		return decodedJWT.getExpiresAt();
	}

	/**
	 * Decodifica e valida o token utilizando a chave secreta e algoritmo HMAC256.
	 *
	 * @param token token JWT
	 * @return objeto {@link DecodedJWT} contendo os dados do token
	 */
	private DecodedJWT getDecodedJWT(String token) {
		final JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256(jwtProperties.getSecretKey().getBytes())).build();
		return jwtVerifier.verify(token);
	}
}