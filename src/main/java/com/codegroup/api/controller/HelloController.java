package com.codegroup.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador de exemplo para teste básico da API.
 *
 * <p>
 * Este endpoint fornece uma resposta estática "Hello Spring Boot Boilerplate",
 * permitindo validar o funcionamento básico da aplicação e a configuração
 * de segurança JWT, uma vez que requer o envio de token no cabeçalho.
 * </p>
 *
 * <p>
 * É útil como healthcheck funcional ou como referência mínima para novos endpoints.
 * </p>
 *
 * <h2>Exemplo de requisição com token JWT:</h2>
 * <pre>{@code
 * curl -H "Authorization: Bearer <token>" http://localhost:8080/hello
 * }</pre>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@RestController
public class HelloController {

	/**
	 * Endpoint simples que retorna uma saudação.
	 *
	 * <p>
	 * Este método pode ser acessado por usuários autenticados via JWT. Serve como
	 * verificação rápida de resposta da API e configuração do token.
	 * </p>
	 *
	 * @return {@link ResponseEntity} contendo a mensagem "Hello Spring Boot Boilerplate"
	 */
	@GetMapping("/hello")
	@Operation(
			tags = "Hello Service",
			description = "Quando você envia o token de autenticação no cabeçalho, este endpoint retorna uma saudação simples.")
	public ResponseEntity<String> sayHello() {
		return ResponseEntity.ok("Hello Spring Boot Boilerplate");
	}
}