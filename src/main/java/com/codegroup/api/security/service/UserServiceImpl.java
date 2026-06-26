package com.codegroup.api.security.service;

import com.codegroup.api.service.UserValidationService;
import com.codegroup.api.model.User;
import com.codegroup.api.model.UserRole;
import com.codegroup.api.security.dto.AuthenticatedUserDto;
import com.codegroup.api.security.dto.RegistrationRequest;
import com.codegroup.api.security.dto.RegistrationResponse;
import com.codegroup.api.security.mapper.UserMapper;
import com.codegroup.api.utils.GeneralMessageAccessor;
import com.codegroup.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Implementação concreta da interface {@link UserService} responsável pela lógica de negócio relacionada a usuários.
 *
 * <p>
 * Esta classe provê os serviços necessários para:
 * </p>
 * <ul>
 *   <li>Cadastro de novos usuários</li>
 *   <li>Consulta de dados completos de usuários persistidos</li>
 *   <li>Fornecimento de informações autenticáveis para geração de token JWT</li>
 * </ul>
 *
 * <p>
 * Ela utiliza componentes auxiliares como {@link UserRepository}, {@link UserMapper},
 * {@link BCryptPasswordEncoder} e {@link GeneralMessageAccessor} para encapsular a lógica
 * de persistência, segurança e internacionalização de mensagens.
 * </p>
 *
 * @see com.codegroup.api.security.dto.RegistrationRequest
 * @see com.codegroup.api.security.dto.AuthenticatedUserDto
 * @since Setembro, 2023
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private static final String REGISTRATION_SUCCESSFUL = "registration_successful";

	/**
	 * Repositório JPA de acesso à entidade {@link User}.
	 */
	private final UserRepository userRepository;

	/**
	 * Utilitário de criptografia de senhas.
	 */
	private final BCryptPasswordEncoder bCryptPasswordEncoder;

	/**
	 * Serviço responsável por validar os dados do usuário antes do cadastro.
	 */
	private final UserValidationService userValidationService;

	/**
	 * Acessor de mensagens internacionalizadas utilizadas nas respostas.
	 */
	private final GeneralMessageAccessor generalMessageAccessor;

	/**
	 * Busca um usuário pelo nome de login.
	 *
	 * @param username nome de login
	 * @return entidade {@link User} persistida
	 */
	@Override
	public User findByUsername(String username) {
		return userRepository.findByUsername(username);
	}

	/**
	 * Realiza o processo completo de registro de um novo usuário.
	 *
	 * <p>
	 * Etapas:
	 * </p>
	 * <ol>
	 *   <li>Validação de unicidade de e-mail e username</li>
	 *   <li>Conversão de DTO para entidade</li>
	 *   <li>Criptografia da senha</li>
	 *   <li>Definição do papel padrão ({@code USER})</li>
	 *   <li>Persistência no banco</li>
	 *   <li>Retorno de mensagem internacionalizada de sucesso</li>
	 * </ol>
	 *
	 * @param registrationRequest objeto com dados de entrada do usuário
	 * @return {@link RegistrationResponse} com mensagem de sucesso
	 */
	@Override
	public RegistrationResponse registration(RegistrationRequest registrationRequest) {
		userValidationService.validateUser(registrationRequest);

		final User user = UserMapper.INSTANCE.convertToUser(registrationRequest);
		user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
		user.setUserRole(UserRole.USER);

		userRepository.save(user);

		final String username = registrationRequest.getUsername();
		final String registrationSuccessMessage =
				generalMessageAccessor.getMessage(null, REGISTRATION_SUCCESSFUL, username);

		log.info("{} registered successfully!", username);

		return new RegistrationResponse(registrationSuccessMessage);
	}

	/**
	 * Retorna os dados necessários para autenticação de um usuário.
	 *
	 * <p>
	 * Os dados são convertidos para o DTO {@link AuthenticatedUserDto} que contém
	 * apenas o necessário para autenticação e geração de token.
	 * </p>
	 *
	 * @param username nome de login
	 * @return DTO com credenciais e perfil do usuário
	 */
	@Override
	public AuthenticatedUserDto findAuthenticatedUserByUsername(String username) {
		final User user = findByUsername(username);
		return UserMapper.INSTANCE.convertToAuthenticatedUserDto(user);
	}
}