package com.codegroup.api.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manipulador global de exceções de validação da API.
 *
 * <p>
 * Esta classe intercepta erros de validação gerados por anotações do Bean Validation
 * (ex: {@code @NotNull}, {@code @Email}, {@code @Size}) quando usados em {@code @RequestBody},
 * convertendo-os em uma resposta padronizada e legível para o cliente.
 * </p>
 *
 * <p>
 * Os erros são coletados a partir da exceção {@link MethodArgumentNotValidException}
 * e retornados em formato de lista, com status HTTP 400 (Bad Request) e data/hora do incidente.
 * </p>
 *
 * <h2>Exemplo de resposta para erro de validação:</h2>
 * <pre>{@code
 * HTTP/1.1 400 Bad Request
 * Content-Type: application/json
 *
 * {
 *   "status": "BAD_REQUEST",
 *   "time": "2023-09-18T15:41:02.124",
 *   "errors": [
 *     "O campo nome é obrigatório",
 *     "E-mail inválido"
 *   ]
 * }
 * }</pre>
 *
 * <h2>Importante:</h2>
 * <ul>
 *   <li>Este advice atua de forma global para toda a aplicação</li>
 *   <li>Os logs de erro são gravados em nível <strong>WARN</strong> com parâmetros inválidos</li>
 * </ul>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@Slf4j
@RestControllerAdvice
public class ValidationAdvice {

	/**
	 * Trata exceções do tipo {@link MethodArgumentNotValidException}, normalmente lançadas
	 * quando objetos enviados via {@code @RequestBody} não passam pelas validações declaradas.
	 *
	 * @param exception exceção capturada contendo os erros de validação
	 * @return {@link ResponseEntity} com {@link ValidationErrorResponse} contendo lista de erros e timestamp
	 */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public final ResponseEntity<ValidationErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {

		final List<FieldError> fieldErrors = exception.getBindingResult().getFieldErrors();

		final List<String> errorList = fieldErrors.stream()
				.map(DefaultMessageSourceResolvable::getDefaultMessage)
				.collect(Collectors.toList());

		final ValidationErrorResponse validationErrorResponse = new ValidationErrorResponse(
				HttpStatus.BAD_REQUEST,
				LocalDateTime.now(),
				errorList
		);

		log.warn("Validation errors : {} , Parameters : {}", errorList, exception.getBindingResult().getTarget());

		return ResponseEntity.status(validationErrorResponse.getStatus()).body(validationErrorResponse);
	}
}