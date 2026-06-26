package com.codegroup.api.configuration;

import com.codegroup.api.security.jwt.JwtAuthenticationEntryPoint;
import com.codegroup.api.security.jwt.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.*;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Configuração global de segurança da aplicação. 
 *
 * <p>
 * Esta classe define a cadeia de filtros de segurança utilizando o Spring Security
 * com autenticação baseada em JWT (JSON Web Token), desabilitando mecanismos
 * tradicionais de sessão e CSRF.
 * </p>
 *
 * <p>
 * Também configura o {@link AuthenticationManager} e define o comportamento
 * padrão para requisições não autenticadas via {@link JwtAuthenticationEntryPoint}.
 * </p>
 *
 * <h2>Recursos acessíveis sem autenticação:</h2>
 * <ul>
 *     <li><code>/register</code></li>
 *     <li><code>/login</code></li>
 *     <li><code>/v3/api-docs/**</code> (Swagger)</li>
 *     <li><code>/swagger-ui/**</code>, <code>/swagger-ui.html</code></li>
 *     <li><code>/actuator/**</code></li>
 * </ul>
 *
 * <p>
 * Todas as demais rotas exigem autenticação JWT válida no cabeçalho <code>Authorization: Bearer &lt;token&gt;</code>.
 * </p>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@Configuration
@RequiredArgsConstructor
public class SecurityConfiguration {

	/**
	 * Filtro personalizado que intercepta as requisições e valida o token JWT.
	 */
	private final JwtAuthenticationFilter jwtAuthenticationFilter;

	/**
	 * Handler que intercepta requisições não autorizadas (401 Unauthorized).
	 */
	private final JwtAuthenticationEntryPoint unauthorizedHandler;


	/**
	 * Bean responsável por expor o {@link AuthenticationManager}, necessário
	 * para autenticações manuais (ex: no login).
	 *
	 * @param authenticationConfiguration configuração base do Spring Security
	 * @return instância de {@link AuthenticationManager}
	 * @throws Exception caso ocorra falha ao recuperar o gerenciador
	 */
	@Bean
	public AuthenticationManager authenticationManager(final AuthenticationConfiguration authenticationConfiguration) throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
	}

	/**
	 * Bean que define a cadeia de filtros de segurança da aplicação.
	 *
	 * <p>
	 * Desativa CSRF e CORS, adiciona o filtro JWT antes do filtro padrão de autenticação,
	 * e define permissões para rotas públicas e privadas. O gerenciamento de sessão é
	 * configurado como "stateless", adequado para uso com JWT.
	 * </p>
	 *
	 * @param http objeto de configuração {@link HttpSecurity}
	 * @return instância da {@link SecurityFilterChain} com todas as regras aplicadas
	 * @throws Exception em caso de erro de configuração
	 */
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		//@formatter:off
		return http
				.csrf(CsrfConfigurer::disable)
				.cors(CorsConfigurer::disable)
				.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
				.authorizeHttpRequests(request -> request.requestMatchers(
								"/register",
								"/login",
								"/v3/api-docs/**",
								"/swagger-ui/**",
								"/swagger-ui.html",
								"/actuator/**",
								"/api/membros/**")
						.permitAll()
						.anyRequest()
						.authenticated())
				.sessionManagement(manager -> manager.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.exceptionHandling(handler -> handler.authenticationEntryPoint(unauthorizedHandler))
				.build();
		//@formatter:on
	}
}