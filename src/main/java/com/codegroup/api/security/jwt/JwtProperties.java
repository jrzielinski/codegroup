package com.codegroup.api.security.jwt;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Propriedades externas de configuração do JWT utilizadas na API. 
 *
 * <p>
 * Esta classe mapeia as configurações definidas no arquivo {@code application.yml} ou {@code application.properties}
 * sob o prefixo <strong>{@code jwt}</strong>, permitindo centralizar os parâmetros de geração e validação
 * de tokens JWT, como emissor, chave secreta e tempo de expiração.
 * </p>
 *
 * <h2>Exemplo de configuração no application.yml:</h2>
 * <pre>{@code
 * jwt:
 *   issuer: springboot-boilerplate
 *   secret-key: a1b2c3d4e5f6g7h8i9j0
 *   expiration-minute: 60
 * }</pre>
 *
 * <h2>Campos mapeados:</h2>
 * <ul>
 *   <li><strong>issuer</strong>: nome do emissor do token (identificador da aplicação)</li>
 *   <li><strong>secretKey</strong>: chave secreta usada na assinatura e verificação do JWT</li>
 *   <li><strong>expirationMinute</strong>: tempo de validade do token em minutos</li>
 * </ul>
 *
 * <p>
 * Essa abordagem segue as boas práticas de externalização de configurações sensíveis e facilita o versionamento
 * e controle de ambientes (dev, prod, staging...).
 * </p>
 *
 * @see org.springframework.boot.context.properties.ConfigurationProperties
 * @see com.codegroup.api.security.jwt.JwtTokenManager
 * @since Outubro, 2022
 */
@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {

	/**
	 * Nome do emissor do token, normalmente o identificador da aplicação.
	 */
	private String issuer;

	/**
	 * Chave secreta utilizada para assinar e validar os tokens JWT.
	 *
	 * <p>Deve ser protegida e mantida fora de controle de versão.</p>
	 */
	private String secretKey;

	/**
	 * Tempo de expiração do token, em minutos.
	 */
	private long expirationMinute;

}