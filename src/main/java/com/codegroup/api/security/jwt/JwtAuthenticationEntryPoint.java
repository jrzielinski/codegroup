package com.codegroup.api.security.jwt;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Componente de segurança que trata acessos não autorizados à API.
 *
 * <p>
 * Esta classe é acionada automaticamente pelo Spring Security quando uma requisição
 * sem autenticação ou com token inválido tenta acessar um recurso protegido.
 * </p>
 *
 * <p>
 * Implementa {@link AuthenticationEntryPoint}, definindo o comportamento padrão
 * para respostas HTTP 401 (Unauthorized).
 * </p>
 *
 * <h2>Exemplo de resposta:</h2>
 * <pre>
 * HTTP/1.1 401 Unauthorized
 * Content-Type: application/json
 *
 * {
 *   "error": "Unauthorized",
 *   "message": "Full authentication is required to access this resource"
 * }
 * </pre>
 *
 * <h2>Fluxo de uso:</h2>
 * <ul>
 *     <li>Ocorre quando não há token JWT ou ele está malformado, expirado ou inválido.</li>
 *     <li>Invocado pelo Spring por meio da configuração definida em {@code SecurityFilterChain}.</li>
 * </ul>
 *
 * @see org.springframework.security.web.AuthenticationEntryPoint
 * @see com.codegroup.api.configuration.SecurityConfiguration
 * @since Setembro, 2023
 */
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

	/**
	 * Manipula requisições não autenticadas.
	 *
	 * <p>
	 * Retorna status HTTP 401 (Unauthorized) com a mensagem de erro fornecida
	 * pela exceção de autenticação.
	 * </p>
	 *
	 * @param request requisição HTTP recebida
	 * @param response resposta HTTP enviada ao cliente
	 * @param authException exceção de autenticação lançada pelo Spring Security
	 * @throws IOException caso ocorra erro ao enviar a resposta
	 */
	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException {
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED, authException.getMessage());
	}
}