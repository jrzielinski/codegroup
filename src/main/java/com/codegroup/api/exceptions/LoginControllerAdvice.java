package com.codegroup.api.exceptions;

import com.codegroup.api.controller.LoginController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/**
 * Manipulador de exceções específico para o {@link LoginController}.
 *
 * <p>
 * Esta classe intercepta exceções lançadas durante o processo de login,
 * especialmente falhas de autenticação como {@link BadCredentialsException},
 * e retorna uma resposta padronizada no formato {@link ApiExceptionResponse}.
 * </p>
 *
 * <p>
 * Ao ser anotada com {@code @RestControllerAdvice(basePackageClasses = LoginController.class)},
 * essa classe limita sua atuação exclusivamente ao escopo do controlador de login,
 * evitando capturas globais desnecessárias.
 * </p>
 *
 * <h2>Exemplo de resposta para credenciais inválidas:</h2>
 * <pre>{@code
 * HTTP/1.1 401 Unauthorized
 * Content-Type: application/json
 *
 * {
 *   "message": "Bad credentials",
 *   "status": "UNAUTHORIZED",
 *   "time": "2023-09-18T14:45:21.032"
 * }
 * }</pre>
 *
 * <p>
 * Essa abordagem promove padronização, clareza e controle sobre os erros apresentados
 * ao cliente durante o processo de autenticação.
 * </p>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@RestControllerAdvice(basePackageClasses = LoginController.class)
public class LoginControllerAdvice {

	/**
	 * Trata exceções do tipo {@link BadCredentialsException} lançadas
	 * quando as credenciais informadas no login são inválidas.
	 *
	 * <p>
	 * Retorna uma resposta com status HTTP 401 (Unauthorized) e corpo padronizado.
	 * </p>
	 *
	 * @param exception instância capturada da exceção {@link BadCredentialsException}
	 * @return {@link ResponseEntity} com {@link ApiExceptionResponse} contendo mensagem, status e timestamp
	 */
	@ExceptionHandler(BadCredentialsException.class)
	ResponseEntity<ApiExceptionResponse> handleRegistrationException(BadCredentialsException exception) {
		final ApiExceptionResponse response = new ApiExceptionResponse(
				exception.getMessage(),
				HttpStatus.UNAUTHORIZED,
				LocalDateTime.now()
		);
		return ResponseEntity.status(response.getStatus()).body(response);
	}
}