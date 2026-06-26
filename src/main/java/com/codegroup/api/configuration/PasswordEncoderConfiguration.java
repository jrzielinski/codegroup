package com.codegroup.api.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Configuração do codificador de senhas da aplicação. 
 *
 * <p>
 * Esta classe define o bean {@link BCryptPasswordEncoder}, responsável por criptografar
 * senhas utilizando o algoritmo BCrypt, amplamente recomendado por sua resistência
 * a ataques de força bruta e rainbow tables.
 * </p>
 *
 * <p>
 * O bean gerado pode ser injetado em qualquer componente da aplicação onde
 * seja necessário codificar ou verificar senhas, como serviços de autenticação
 * e cadastros de usuários.
 * </p>
 *
 * <h2>Exemplo de uso em um service:</h2>
 * <pre>{@code
 * @Autowired
 * private BCryptPasswordEncoder passwordEncoder;
 *
 * public void cadastrarUsuario(String senha) {
 *     String senhaCriptografada = passwordEncoder.encode(senha);
 *     // salvar usuário com senhaCriptografada
 * }
 * }</pre>
 *
 * @author J R Zielinski
 * @since Março, 2023
 */
@Configuration
public class PasswordEncoderConfiguration {

	/**
	 * Bean responsável por fornecer instância do codificador BCrypt.
	 *
	 * <p>
	 * Esta instância pode ser usada para codificar senhas com salt aleatório,
	 * garantindo segurança adicional no armazenamento.
	 * </p>
	 *
	 * @return instância singleton de {@link BCryptPasswordEncoder}
	 */
	@Bean
	public BCryptPasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}

}