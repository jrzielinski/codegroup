package com.codegroup.api.exceptions;

import com.codegroup.api.controller.RegistrationController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/**
 * Manipulador de exceções específico para o {@link RegistrationController}.
 *
 * <p>
 * Esta classe trata exceções do tipo {@link RegistrationException}, que podem ocorrer
 * durante o processo de registro de novos usuários. Ao capturar a exceção,
 * é retornada uma resposta padronizada com status 400 (Bad Request),
 * contendo detalhes sobre o erro ocorrido.
 * </p>
 *
 * <p>
 * A anotação {@code @RestControllerAdvice(basePackageClasses = RegistrationController.class)}
 * restringe a atuação do advice ao escopo do controlador de registro,
 * evitando interferência em outros módulos.
 * </p>
 *
 * <h2>Exemplo de resposta para erro de registro:</h2>
 * <pre>{@code
 * HTTP/1.1 400 Bad Request
 * Content-Type: application/json
 *
 * {
 *   "message": "E-mail já cadastrado",
 *   "status": "BAD_REQUEST",
 *   "time": "2023-09-18T15:12:03.547"
 * }
 * }</pre>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@RestControllerAdvice(basePackageClasses = RegistrationController.class)
public class RegistrationControllerAdvice {

	/**
	 * Manipula exceções de tipo {@link RegistrationException} lançadas
	 * durante o processo de cadastro de novos usuários.
	 *
	 * <p>
	 * A resposta retornada contém uma mensagem explicativa, status HTTP 400
	 * e timestamp do erro, encapsulados em {@link ApiExceptionResponse}.
	 * </p>
	 *
	 * @param exception instância da exceção lançada
	 * @return {@link ResponseEntity} com o corpo do erro e status 400 (Bad Request)
	 */
	@ExceptionHandler(RegistrationException.class)
	ResponseEntity<ApiExceptionResponse> handleRegistrationException(RegistrationException exception) {

		final ApiExceptionResponse response = new ApiExceptionResponse(
				exception.getErrorMessage(),
				HttpStatus.BAD_REQUEST,
				LocalDateTime.now()
		);

		return ResponseEntity.status(response.getStatus()).body(response);
	}
}