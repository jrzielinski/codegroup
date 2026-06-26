package com.codegroup.api.security.jwt;

import com.codegroup.api.security.service.UserDetailsServiceImpl;
import com.codegroup.api.security.utils.SecurityConstants;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.util.Strings;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;

/**
 * Filtro responsável por interceptar requisições HTTP e validar o token JWT.
 *
 * <p>
 * Este filtro é executado uma vez por requisição ({@link OncePerRequestFilter}) e tem como
 * responsabilidade extrair o token do cabeçalho {@code Authorization}, validar sua autenticidade,
 * extrair o usuário associado e inserir os dados de autenticação no {@link SecurityContext}.
 * </p>
 *
 * <h2>Fluxo resumido do filtro:</h2>
 * <ol>
 *   <li>Lê o cabeçalho {@code Authorization}</li>
 *   <li>Verifica o prefixo {@code Bearer }</li>
 *   <li>Extrai o token JWT e obtém o nome do usuário</li>
 *   <li>Valida o token e carrega o usuário da base de dados</li>
 *   <li>Cria um objeto {@link UsernamePasswordAuthenticationToken} e o injeta no contexto de segurança</li>
 * </ol>
 *
 * <h2>Exemplo de cabeçalho válido:</h2>
 * <pre>{@code
 * Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
 * }</pre>
 *
 * <p>
 * Caso o token seja inválido, expirado ou inexistente, a requisição segue normalmente
 * sem autenticação, cabendo à camada de segurança barrar o acesso a recursos protegidos.
 * </p>
 *
 * @see com.codegroup.api.security.jwt.JwtTokenManager
 * @see com.codegroup.api.security.service.UserDetailsServiceImpl
 * @see com.codegroup.api.configuration.SecurityConfiguration
 * @since Setembro, 2023
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	/**
	 * Componente responsável por gerar, validar e extrair informações do token JWT.
	 */
	private final JwtTokenManager jwtTokenManager;

	/**
	 * Serviço responsável por carregar os dados do usuário com base no username extraído do token.
	 */
	private final UserDetailsServiceImpl userDetailsService;


    /**
	 * Executa a filtragem da requisição, interceptando e validando o token JWT.
	 *
	 * @param request  requisição HTTP recebida
	 * @param response resposta HTTP que será enviada
	 * @param chain    cadeia de filtros do Spring Security
	 * @throws IOException em caso de erro de leitura
	 * @throws ServletException em caso de erro de fluxo de filtro
	 */
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		final String header = request.getHeader(SecurityConstants.HEADER_STRING);

		String username = null;
		String authToken = null;

		if (Objects.nonNull(header) && header.startsWith(SecurityConstants.TOKEN_PREFIX)) {
			authToken = header.replace(SecurityConstants.TOKEN_PREFIX, Strings.EMPTY);

			try {
				username = jwtTokenManager.getUsernameFromToken(authToken);
			} catch (Exception e) {
				log.error("Authentication Exception : {}", e.getMessage());
				chain.doFilter(request, response);
				return;
			}
		}

		final SecurityContext securityContext = SecurityContextHolder.getContext();

		final boolean canBeStartTokenValidation = Objects.nonNull(username) && Objects.isNull(securityContext.getAuthentication());

		if (!canBeStartTokenValidation) {
			chain.doFilter(request, response);
			return;
		}

		final UserDetails user = userDetailsService.loadUserByUsername(username);
		final boolean validToken = jwtTokenManager.validateToken(authToken, user.getUsername());

		if (!validToken) {
			chain.doFilter(request, response);
			return;
		}

		final UsernamePasswordAuthenticationToken authentication =
				new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());

		authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
		securityContext.setAuthentication(authentication);

		log.info("Authentication successful. Logged in username : {} ", username);

		chain.doFilter(request, response);
	}
}