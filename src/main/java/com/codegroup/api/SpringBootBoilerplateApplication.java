package com.codegroup.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Classe principal da aplicação. API.
 *
 * <p>
 * Responsável por iniciar o contexto Spring Boot e carregar todos os componentes
 * configurados, incluindo repositórios, serviços e controladores REST.
 * </p>
 *
 * <h2>Principais anotações utilizadas:</h2>
 *
 * <ul>
 *   <li><b>{@code @SpringBootApplication}</b>: Atalho para {@code @Configuration}, {@code @EnableAutoConfiguration} e {@code @ComponentScan}</li>
 *   <li><b>{@code @EnableJpaRepositories}</b>: Ativa o suporte a repositórios Spring Data JPA</li>
 *   <li><b>{@code @EnableAspectJAutoProxy}</b>: Permite o uso de programação orientada a aspectos (AOP) com proxies</li>
 * </ul>
 *
 * <h2>Execução da aplicação:</h2>
 * <pre>{@code
 * public static void main(String[] args) {
 *     SpringApplication.run(SpringBootBoilerplateApplication.class, args);
 * }
 * }</pre>
 *
 * <h2>Uso recomendado:</h2>
 * Execute esta classe como uma aplicação Java padrão em ambiente local, ou empacote como JAR para uso em servidores externos.
 *
 * @author J R Zielinski
 * @since Setembro, 2023
 */
@SpringBootApplication
@EnableJpaRepositories
@EnableAspectJAutoProxy
public class SpringBootBoilerplateApplication {

	/**
	 * Ponto de entrada principal da aplicação Spring Boot.
	 *
	 * @param args argumentos de linha de comando
	 */
	public static void main(String[] args) {
		SpringApplication.run(SpringBootBoilerplateApplication.class, args);
	}
}