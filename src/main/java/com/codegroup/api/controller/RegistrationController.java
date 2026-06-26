package com.codegroup.api.controller;

import com.codegroup.api.security.dto.RegistrationRequest;
import com.codegroup.api.security.dto.RegistrationResponse;
import com.codegroup.api.security.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador responsável pelo processo de registro de novos usuários no sistema. 
 *
 * <p>
 * Este endpoint permite que novos usuários se registrem enviando suas informações básicas,
 * como nome, e-mail, senha e outros dados definidos em {@link RegistrationRequest}.
 * Após o processamento, o serviço retorna uma confirmação com os dados essenciais do novo usuário.
 * </p>
 *
 * <p>
 * O processo é orquestrado por {@link UserService}, que executa a lógica de validação,
 * persistência e montagem da resposta {@link RegistrationResponse}.
 * </p>
 *
 * <h2>Exemplo de Requisição:</h2>
 * <pre>{@code
 * POST /register
 * Content-Type: application/json
 *
 * {
 *   "username": "johndoe",
 *   "email": "john@example.com",
 *   "password": "123456"
 * }
 * }</pre>
 *
 * <h2>Exemplo de Resposta:</h2>
 * <pre>{@code
 * {
 *   "id": "64f2c2d3e2a4e23c91a8a9a7",
 *   "username": "johndoe",
 *   "email": "john@example.com",
 *   "message": "Usuário registrado com sucesso!"
 * }
 * }</pre>
 *
 * <p>
 * Caso os dados enviados sejam inválidos, será retornado erro HTTP 400 (Bad Request),
 * com mensagens de validação específicas conforme definido nos constraints de {@link RegistrationRequest}.
 * </p>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/register")
public class RegistrationController {

	/**
	 * Serviço de gerenciamento de usuários, responsável por operações como registro e validação de contas.
	 */
	private final UserService userService;


    /**
	 * Realiza o registro de um novo usuário com base nas informações enviadas.
	 *
	 * <p>
	 * Os dados devem ser enviados no formato JSON e validados conforme as anotações do bean {@link RegistrationRequest}.
	 * A resposta contém informações básicas do usuário criado e uma mensagem de sucesso.
	 * </p>
	 *
	 * @param registrationRequest objeto contendo os dados de entrada do usuário
	 * @return {@link ResponseEntity} com {@link RegistrationResponse} e status HTTP 201 (CREATED)
	 */
	@PostMapping
	@Operation(
			tags = "Register Service",
			description = "Permite registrar um novo usuário no sistema com as informações obrigatórias.")
	public ResponseEntity<RegistrationResponse> registrationRequest(@Valid @RequestBody RegistrationRequest registrationRequest) {

		final RegistrationResponse registrationResponse = userService.registration(registrationRequest);

		return ResponseEntity.status(HttpStatus.CREATED).body(registrationResponse);
	}
}