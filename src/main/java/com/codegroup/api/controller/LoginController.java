package com.codegroup.api.controller;

import com.codegroup.api.security.dto.LoginRequest;
import com.codegroup.api.security.dto.LoginResponse;
import com.codegroup.api.security.jwt.JwtTokenService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador responsável pelo processo de autenticação da API.
 *
 * <p>
 * Este endpoint expõe o serviço de login que, ao receber credenciais válidas,
 * gera e retorna um token JWT. Esse token poderá ser utilizado em chamadas
 * autenticadas subsequentes por meio do cabeçalho
 * <code>Authorization: Bearer &lt;token&gt;</code>.
 * </p>
 *
 * <p>
 * O processo utiliza {@link JwtTokenService} para realizar a validação e
 * construção
 * do objeto {@link LoginResponse}, que inclui o token e, opcionalmente, dados
 * do usuário.
 * </p>
 *
 * <h2>Exemplo de Requisição:</h2>
 * 
 * <pre>{@code
 * POST /login
 * Content-Type: application/json
 *
 * {
 *   "username": "admin",
 *   "password": "123456"
 * }
 * }</pre>
 *
 * <h2>Exemplo de Resposta:</h2>
 * 
 * <pre>{@code
 * {
 *   "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
 *   "type": "Bearer",
 *   "expiresIn": 3600
 * }
 * }</pre>
 *
 * <p>
 * Caso as credenciais estejam incorretas, será retornado um erro HTTP 401
 * (Unauthorized).
 * </p>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/login")
public class LoginController {

	/**
	 * Serviço responsável pela geração e validação de tokens JWT.
	 */
	private final JwtTokenService jwtTokenService;

	/**
	 * Realiza o login do usuário a partir das credenciais informadas e retorna um
	 * token JWT.
	 *
	 * <p>
	 * O corpo da requisição deve conter um JSON válido de {@link LoginRequest},
	 * validado com Bean Validation (@Valid).
	 * </p>
	 *
	 * @param loginRequest objeto contendo usuário e senha
	 * @return {@link ResponseEntity} com {@link LoginResponse} incluindo token,
	 *         tipo e expiração
	 */
	@PostMapping
	@Operation(tags = "Login Service", description = "Você deve realizar login com credenciais válidas para obter o token JWT com sucesso.")
	public ResponseEntity<LoginResponse> loginRequest(@Valid @RequestBody LoginRequest loginRequest) {

		final LoginResponse loginResponse = jwtTokenService.getLoginResponse(loginRequest);

		return ResponseEntity.ok(loginResponse);
	}
}