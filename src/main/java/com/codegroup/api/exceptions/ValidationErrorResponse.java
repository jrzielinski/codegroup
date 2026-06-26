package com.codegroup.api.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Estrutura de resposta padronizada para erros de validação na API. 
 *
 * <p>
 * Esta classe é utilizada em conjunto com {@link ValidationAdvice} para
 * formatar erros de validação de campos (ex: @NotNull, @Email) e retornar
 * uma lista descritiva ao cliente com as mensagens violadas.
 * </p>
 *
 * <h2>Formato esperado da resposta:</h2>
 * <pre>{@code
 * {
 *   "status": "BAD_REQUEST",
 *   "time": "2023-09-18T15:50:22.194",
 *   "message": [
 *     "O campo nome é obrigatório",
 *     "E-mail inválido"
 *   ]
 * }
 * }</pre>
 *
 * <p>
 * Pode ser estendido no futuro para incluir nome do campo, códigos internos, entre outros dados.
 * </p>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@Getter
@Setter
@NoArgsConstructor
public class ValidationErrorResponse {

	/**
	 * Status HTTP retornado (normalmente 400).
	 */
	private HttpStatus status;

	/**
	 * Data e hora exata do erro.
	 */
	private LocalDateTime time;

	/**
	 * Lista de mensagens de erro de validação.
	 */
	private List<String> message;

	/**
	 * Construtor auxiliar para facilitar a criação da resposta.
	 *
	 * @param status código de status HTTP
	 * @param time timestamp do erro
	 * @param message lista de mensagens de validação
	 */
	public ValidationErrorResponse(HttpStatus status, LocalDateTime time, List<String> message) {
		this.status = status;
		this.time = time;
		this.message = message;
	}

	/**
	 * Retorna o valor numérico do código de status HTTP.
	 *
	 * @return inteiro representando o código de status (ex: 400)
	 */
	public int getStatusCode() {
		return status != null ? status.value() : 0;
	}
}