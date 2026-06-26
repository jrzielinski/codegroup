package com.codegroup.api.configuration;

import com.codegroup.api.utils.ProjectConstants;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

/**
 * Configuração centralizada de fontes de mensagens da aplicação. 
 *
 * <p>
 * Esta classe define beans do Spring responsáveis por carregar arquivos de mensagens
 * de diferentes contextos (mensagens gerais, mensagens de exceção e mensagens de validação)
 * utilizando o `ReloadableResourceBundleMessageSource`, garantindo suporte a internacionalização
 * e recarregamento automático de recursos sem reiniciar a aplicação.
 * </p>
 *
 * <p>
 * Também configura o bean `LocalValidatorFactoryBean`, permitindo que mensagens de validação
 * JSR-303 sejam resolvidas a partir do arquivo `ValidationMessages.properties`.
 * </p>
 *
 * <h2>Localização dos Arquivos</h2>
 * <ul>
 *     <li><strong>Mensagens Gerais:</strong> {@code /messages/general/GeneralMessages.properties}</li>
 *     <li><strong>Mensagens de Exceção:</strong> {@code /messages/exception/ExceptionMessages.properties}</li>
 *     <li><strong>Mensagens de Validação:</strong> {@code /messages/validation/ValidationMessages.properties}</li>
 * </ul>
 *
 * <h2>Exemplo de uso em validação:</h2>
 * <pre>{@code
 * @NotBlank(message = "{user.name.required}")
 * private String name;
 * }</pre>
 *
 * <p>
 * Certifique-se de que os arquivos estejam corretamente localizados no classpath
 * e que sigam a codificação definida em {@link ProjectConstants#DEFAULT_ENCODING}.
 * </p>
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@Configuration
public class MessageConfiguration {

	/**
	 * Define a fonte de mensagens gerais da aplicação.
	 *
	 * @return instância de {@link MessageSource} com base no arquivo GeneralMessages.properties
	 */
	@Bean
	MessageSource generalMessageSource() {
		final ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
		messageSource.setBasename("classpath:/messages/general/GeneralMessages");
		messageSource.setDefaultEncoding(ProjectConstants.DEFAULT_ENCODING);
		return messageSource;
	}

	/**
	 * Define a fonte de mensagens de exceções da aplicação.
	 *
	 * @return instância de {@link MessageSource} com base no arquivo ExceptionMessages.properties
	 */
	@Bean
	MessageSource exceptionMessageSource() {
		final ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
		messageSource.setBasename("classpath:/messages/exception/ExceptionMessages");
		messageSource.setDefaultEncoding(ProjectConstants.DEFAULT_ENCODING);
		return messageSource;
	}

	/**
	 * Define a fonte de mensagens de validação para uso em Bean Validation (JSR-303).
	 *
	 * @return instância de {@link MessageSource} com base no arquivo ValidationMessages.properties
	 */
	@Bean
	public MessageSource validationMessageSource() {
		final ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
		messageSource.setBasename("classpath:/messages/validation/ValidationMessages");
		messageSource.setDefaultEncoding(ProjectConstants.DEFAULT_ENCODING);
		return messageSource;
	}

	/**
	 * Define o validador padrão do Spring com suporte a mensagens internacionalizadas.
	 *
	 * <p>
	 * Este bean permite que o Spring utilize o arquivo de mensagens de validação para retornar
	 * erros com texto personalizado e internacionalizado.
	 * </p>
	 *
	 * @return instância de {@link LocalValidatorFactoryBean} com fonte de mensagens configurada
	 */
	@Bean
	public LocalValidatorFactoryBean getValidator() {
		final LocalValidatorFactoryBean bean = new LocalValidatorFactoryBean();
		bean.setValidationMessageSource(validationMessageSource());
		return bean;
	}
}