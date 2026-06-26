package com.codegroup.api.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

/**
 * Estrutura padrão de resposta para exceções tratadas na API. 
 *
 * <p>
 * Esta classe representa um payload consistente de erro que será retornado ao cliente
 * sempre que uma exceção for capturada por um handler global (ex: {@code @ControllerAdvice}).
 * Facilita o consumo por aplicações front-end e serviços externos, mantendo padronização
 * em mensagens de erro.
 * </p>
 *
 * <h2>Formato esperado da resposta de erro:</h2>
 * <pre>{@code
 * {
 *   "message": "Recurso não encontrado",
 *   "status": "NOT_FOUND",
 *   "time": "2023-09-18T14:33:52.001"
 * }
 * }</pre>
 *
 * <p>
 * Pode ser estendido futuramente para incluir mais detalhes, como código interno,
 * lista de erros de validação, campo causador, etc.
 * </p>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiExceptionResponse {

	/**
	 * Mensagem amigável ou técnica que descreve o erro ocorrido.
	 */
	private String message;

	/**
	 * Status HTTP associado à exceção, por exemplo: 404, 400, 500.
	 */
	private HttpStatus status;

	/**
	 * Data e hora exata em que o erro foi gerado no backend.
	 */
	private LocalDateTime time;


	public int getStatus() {
		return 0;
	}
}