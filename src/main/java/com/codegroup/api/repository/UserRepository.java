package com.codegroup.api.repository;

import com.codegroup.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositório JPA responsável pelas operações de acesso a dados da entidade {@link User}.
 *
 * <p>
 * Esta interface permite realizar operações CRUD e consultas específicas sobre
 * os usuários do sistema, utilizando a infraestrutura do Spring Data JPA.
 * </p>
 *
 * <p>
 * Os métodos customizados seguem convenções de nomenclatura do Spring Data, permitindo
 * geração automática de queries baseadas no nome dos métodos.
 * </p>
 *
 * <h2>Principais funcionalidades:</h2>
 * <ul>
 *     <li>Buscar usuário por nome de login</li>
 *     <li>Verificar existência de usuário por e-mail</li>
 *     <li>Verificar existência de usuário por nome de login</li>
 *     <li>Realizar todas as operações padrão do {@link JpaRepository}</li>
 * </ul>
 *
 * <h2>Exemplo de uso em um serviço:</h2>
 * <pre>{@code
 * if (userRepository.existsByEmail(email)) {
 *     throw new RegistrationException("E-mail já está em uso.");
 * }
 *
 * User user = userRepository.findByUsername("admin");
 * }</pre>
 *
 * @see com.codegroup.api.model.User
 * @see org.springframework.data.jpa.repository.JpaRepository
 * @since Setembro, 2023
 */
public interface UserRepository extends JpaRepository<User, Long> {

	/**
	 * Busca um usuário pelo nome de login (username).
	 *
	 * @param username nome de login do usuário
	 * @return instância de {@link User} correspondente, ou {@code null} se não encontrado
	 */
	User findByUsername(String username);

	/**
	 * Verifica se já existe um usuário com o e-mail informado.
	 *
	 * @param email e-mail a ser verificado
	 * @return {@code true} se existir, {@code false} caso contrário
	 */
	boolean existsByEmail(String email);

	/**
	 * Verifica se já existe um usuário com o nome de login informado.
	 *
	 * @param username nome de login a ser verificado
	 * @return {@code true} se existir, {@code false} caso contrário
	 */
	boolean existsByUsername(String username);
}