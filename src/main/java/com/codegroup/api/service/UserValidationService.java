package com.codegroup.api.service;

import com.codegroup.api.utils.ExceptionMessageAccessor;
import com.codegroup.api.exceptions.RegistrationException;
import com.codegroup.api.repository.UserRepository;
import com.codegroup.api.security.dto.RegistrationRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável por validar os dados de um usuário antes do cadastro.
 *
 * <p>
 * Essa classe encapsula as regras de negócio relacionadas à validação de unicidade de
 * e-mail e nome de usuário, lançando exceções apropriadas quando violações são encontradas.
 * </p>
 *
 * <h2>Responsabilidades:</h2>
 * <ul>
 *   <li>Verificar se o e-mail já está em uso</li>
 *   <li>Verificar se o username já está em uso</li>
 *   <li>Lançar exceções com mensagens internacionalizadas</li>
 * </ul>
 *
 * <h2>Exemplo de uso:</h2>
 * <pre>{@code
 * userValidationService.validateUser(registrationRequest);
 * }</pre>
 *
 * @see com.codegroup.api.exceptions.RegistrationException
 * @see com.codegroup.api.utils.ExceptionMessageAccessor
 * @since Setembro, 2023
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserValidationService {

	private static final String EMAIL_ALREADY_EXISTS = "email_already_exists";
	private static final String USERNAME_ALREADY_EXISTS = "username_already_exists";

	/**
	 * Repositório de acesso à persistência de usuários.
	 */
	private final UserRepository userRepository;

	/**
	 * Utilitário de acesso a mensagens de erro internacionalizadas.
	 */
	private final ExceptionMessageAccessor exceptionMessageAccessor;

	/**
	 * Valida os dados de um {@link RegistrationRequest} antes do cadastro.
	 *
	 * <p>
	 * Verifica se já existe um usuário com o mesmo e-mail ou username.
	 * Em caso de duplicidade, uma {@link RegistrationException} é lançada com
	 * mensagem apropriada.
	 * </p>
	 *
	 * @param registrationRequest DTO com dados de entrada do usuário
	 * @throws RegistrationException se o e-mail ou username já estiverem registrados
	 */
	public void validateUser(RegistrationRequest registrationRequest) {
		final String email = registrationRequest.getEmail();
		final String username = registrationRequest.getUsername();

		checkEmail(email);
		checkUsername(username);
	}

	/**
	 * Verifica se o username já está cadastrado no sistema.
	 *
	 * @param username nome de login a ser validado
	 * @throws RegistrationException se o nome já existir
	 */
	private void checkUsername(String username) {
		final boolean existsByUsername = userRepository.existsByUsername(username);

		if (existsByUsername) {
			log.warn("{} is already being used!", username);

			final String existsUsernameMessage =
					exceptionMessageAccessor.getMessage(null, USERNAME_ALREADY_EXISTS);
			throw new RegistrationException(existsUsernameMessage);
		}
	}

	/**
	 * Verifica se o e-mail já está cadastrado no sistema.
	 *
	 * @param email e-mail a ser validado
	 * @throws RegistrationException se o e-mail já existir
	 */
	private void checkEmail(String email) {
		final boolean existsByEmail = userRepository.existsByEmail(email);

		if (existsByEmail) {
			log.warn("{} is already being used!", email);

			final String existsEmailMessage =
					exceptionMessageAccessor.getMessage(null, EMAIL_ALREADY_EXISTS);
			throw new RegistrationException(existsEmailMessage);
		}
	}
}