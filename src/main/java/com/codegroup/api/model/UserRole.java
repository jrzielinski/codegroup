package com.codegroup.api.model;

/**
 * Enumeração que define os perfis (papeis) de acesso dos usuários no sistema. 
 *
 * <p>
 * Esta enum é utilizada pela entidade {@link com.codegroup.api.model.User}
 * para determinar os níveis de permissão e acesso de cada usuário à API.
 * </p>
 *
 * <p>
 * Os valores são armazenados como {@code String} no banco de dados,
 * conforme anotação {@code @Enumerated(EnumType.STRING)} aplicada na entidade {@code User}.
 * </p>
 *
 * <h2>Perfis disponíveis:</h2>
 * <ul>
 *     <li>{@code USER} – Acesso padrão com permissões limitadas (usuário comum)</li>
 *     <li>{@code ADMIN} – Acesso total ao sistema, incluindo operações administrativas</li>
 * </ul>
 *
 * <h2>Exemplo de uso em código:</h2>
 * <pre>{@code
 * if (user.getUserRole() == UserRole.ADMIN) {
 *     // liberar acesso administrativo
 * }
 * }</pre>
 *
 * <h2>Boas práticas:</h2>
 * <ul>
 *   <li>Utilizar enums no lugar de {@code String} ou {@code int} para perfis facilita a manutenção e leitura do código.</li>
 *   <li>Adicionar novos perfis no futuro exige apenas a inclusão de novos valores nesta enum.</li>
 * </ul>
 *
 * @see com.codegroup.api.model.User
 * @since Setembro, 2023
 */
public enum UserRole {

	/**
	 * Usuário padrão com permissões limitadas.
	 */
	USER,

	/**
	 * Administrador do sistema com acesso completo.
	 */
	ADMIN
}