package com.codegroup.api.configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.Getter;
import lombok.Setter;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static io.swagger.v3.oas.models.security.SecurityScheme.Type.HTTP;

/**
 * Configuração do Swagger (OpenAPI 3) da aplicação. 
 *
 * <p>
 * Esta classe centraliza as configurações relacionadas à documentação da API,
 * utilizando a biblioteca <strong>springdoc-openapi</strong> para gerar e organizar os recursos OpenAPI 3.
 * As propriedades são carregadas via <code>application.yml</code> com prefixo <code>swagger.*</code>,
 * permitindo customização dinâmica de nome, versão, licença e contato.
 * </p>
 *
 * <h2>Funcionalidades configuradas:</h2>
 * <ul>
 *     <li>Definição de metadados da API (título, versão, descrição, contato, licença)</li>
 *     <li>Habilitação de segurança via JWT (Bearer)</li>
 *     <li>Separação de grupos de endpoints:
 *         <ul>
 *             <li><strong>Management Api</strong>: para endpoints <code>/actuator/**</code></li>
 *             <li><strong>Default Api</strong>: para todos os demais endpoints</li>
 *         </ul>
 *     </li>
 * </ul>
 *
 * <h2>Exemplo de configuração no <code>application.yml</code>:</h2>
 * <pre>{@code
 * swagger:
 *   app-name: Spring Boot Boilerplate API
 *   app-description: API para gerenciamento de produtos Boilerplate
 *   app-version: 1.0.0
 *   app-license: MIT License
 *   app-license-url: https://opensource.org/licenses/MIT
 *   contact-name: Support
 *   contact-url: https://example.com
 *   contact-mail: contact@example.com
 * }</pre>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "swagger")
public class SwaggerConfiguration {

	/**
	 * Nome da aplicação exibido na documentação da API.
	 */
	private String appName;

	/**
	 * Descrição funcional da API.
	 */
	private String appDescription;

	/**
	 * Versão atual da API.
	 */
	private String appVersion;

	/**
	 * Nome da licença utilizada.
	 */
	private String appLicense;

	/**
	 * URL da licença da aplicação.
	 */
	private String appLicenseUrl;

	/**
	 * Nome da pessoa ou equipe de contato.
	 */
	private String contactName;

	/**
	 * URL da organização responsável.
	 */
	private String contactUrl;

	/**
	 * E-mail de contato técnico/comercial.
	 */
	private String contactMail;

	/**
	 * Cria o objeto OpenAPI contendo todas as informações básicas e configurações de segurança.
	 *
	 * <p>
	 * Este bean define o esquema JWT como padrão para autenticação, que será utilizado por ferramentas
	 * como Swagger UI para habilitar o envio de tokens no cabeçalho Authorization.
	 * </p>
	 *
	 * @return instância configurada de {@link OpenAPI}
	 */
	@Bean
	public OpenAPI openAPI() {
		final Info apiInformation = getApiInformation();
		final Components components = new Components();

		final String schemeName = "bearerAuth";
		components.addSecuritySchemes(schemeName,
				new SecurityScheme()
						.name(schemeName)
						.type(HTTP)
						.scheme("Bearer")
						.bearerFormat("JWT"));

		final OpenAPI openAPI = new OpenAPI();
		openAPI.setInfo(apiInformation);
		openAPI.setComponents(components);
		openAPI.addSecurityItem(new SecurityRequirement().addList(schemeName));

		return openAPI;
	}

	/**
	 * Constrói o objeto {@link Info} contendo título, versão, licença e informações de contato.
	 *
	 * @return objeto {@link Info} com metadados da API
	 */
	private Info getApiInformation() {
		final License license = new License();
		license.setName(appLicense);
		license.setUrl(appLicenseUrl);

		final Contact contact = new Contact();
		contact.setName(contactName);
		contact.setUrl(contactUrl);
		contact.setEmail(contactMail);

		final Info info = new Info();
		info.setTitle(appName);
		info.setVersion(appVersion);
		info.setDescription(appDescription);
		info.setLicense(license);
		info.setContact(contact);

		return info;
	}

	/**
	 * Grupo Swagger para a API de gerenciamento (endpoints do Actuator).
	 *
	 * <p>
	 * Permite exibir os endpoints técnicos da aplicação como um grupo separado no Swagger UI.
	 * </p>
	 *
	 * @return {@link GroupedOpenApi} para o grupo "Management Api"
	 */
	@Bean
	GroupedOpenApi managementApi() {
		return GroupedOpenApi.builder()
				.pathsToMatch("/actuator/**")
				.group("Management Api")
				.build();
	}

	/**
	 * Grupo Swagger padrão para os endpoints de negócio da API.
	 *
	 * @return {@link GroupedOpenApi} para o grupo "Default Api"
	 */
	@Bean
	GroupedOpenApi defaultApi() {
		return GroupedOpenApi.builder()
				.pathsToExclude("/actuator/**")
				.group("Default Api")
				.build();
	}
}