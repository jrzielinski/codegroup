package com.codegroup.api.security.mapper;

import com.codegroup.api.model.User;
import com.codegroup.api.security.dto.AuthenticatedUserDto;
import com.codegroup.api.security.dto.RegistrationRequest;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * Interface de mapeamento entre DTOs e entidades do domínio de usuários na API. 
 *
 * <p>
 * Esta interface utiliza a biblioteca <strong>MapStruct</strong> para gerar automaticamente
 * código de conversão entre os objetos {@link User}, {@link RegistrationRequest} e {@link AuthenticatedUserDto}.
 * O uso do MapStruct garante alta performance, tipo seguro em tempo de compilação
 * e reduz boilerplate de mapeamentos manuais.
 * </p>
 *
 * <p>
 * A política {@code ReportingPolicy.IGNORE} evita avisos para campos não mapeados explicitamente,
 * o que é útil quando as classes de origem/destino possuem campos que não são necessários no mapeamento atual.
 * </p>
 *
 * <h2>Exemplo de uso:</h2>
 * <pre>{@code
 * // Convertendo DTO de registro para entidade persistente:
 * User user = UserMapper.INSTANCE.convertToUser(registrationRequest);
 *
 * // Convertendo entidade para DTO autenticado:
 * AuthenticatedUserDto dto = UserMapper.INSTANCE.convertToAuthenticatedUserDto(user);
 * }</pre>
 *
 * @see User
 * @see RegistrationRequest
 * @see AuthenticatedUserDto
 * @since Setembro, 2023
 */
@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

	/**
	 * Instância singleton gerada automaticamente pelo MapStruct.
	 */
	UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

	/**
	 * Converte um objeto {@link RegistrationRequest} (DTO de entrada) para a entidade {@link User}.
	 *
	 * @param registrationRequest DTO contendo dados fornecidos no cadastro
	 * @return entidade {@link User} pronta para persistência
	 */
	User convertToUser(RegistrationRequest registrationRequest);

	/**
	 * Converte uma entidade {@link User} para um DTO {@link AuthenticatedUserDto},
	 * geralmente utilizado para retorno interno após autenticação.
	 *
	 * @param user entidade persistente de usuário
	 * @return DTO contendo dados essenciais de autenticação
	 */
	AuthenticatedUserDto convertToAuthenticatedUserDto(User user);

	/**
	 * Converte um DTO {@link AuthenticatedUserDto} de volta para a entidade {@link User}.
	 * Usado tipicamente na construção de tokens JWT a partir de um objeto intermediário.
	 *
	 * @param authenticatedUserDto objeto autenticado intermediário
	 * @return entidade {@link User} reconstruída a partir do DTO
	 */
	User convertToUser(AuthenticatedUserDto authenticatedUserDto);
}