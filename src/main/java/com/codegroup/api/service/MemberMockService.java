package com.codegroup.api.service;

import com.codegroup.api.dto.MemberResponse;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Serviço mock que simula uma API externa de consulta de membros da organização.
 * <p>
 * Este serviço substitui uma integração real com um sistema de RH ou diretório
 * corporativo (como LDAP/Active Directory). Fornece uma lista pré-definida de
 * 10 membros com dados fictícios para validação das funcionalidades de associação
 * membro-projeto durante o desenvolvimento e testes.
 * </p>
 *
 * <p><b>Dados mockados:</b></p>
 * <ul>
 *   <li>10 membros com id, nome, cargo, e-mail e departamento</li>
 *   <li>Distribuição entre diferentes departamentos (TI, RH, Financeiro, etc.)</li>
 *   <li>Cargos variados (Desenvolvedor, Analista, Gerente, Diretor, etc.)</li>
 * </ul>
 *
 * <p>
 * <b>Nota:</b> Em ambiente de produção, este serviço deve ser substituído por
 * uma chamada HTTP a uma API real de membros, ou substituído por um
 * {@code @FeignClient} ou {@code WebClient}.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see MemberResponse
 */
@Service
public class MemberMockService {

    /** Lista interna de membros mockados, imutável após inicialização. */
    private final List<MemberResponse> membros = new ArrayList<>();

    /**
     * Inicializa a lista de membros mockados com dados fictícios.
     * <p>
     * Executado automaticamente após a construção do bean pelo Spring.
     * Popula 10 membros com nomes, cargos, e-mails e departamentos variados
     * para simular uma organização diversificada.
     * </p>
     */
    @PostConstruct
    public void init() {
        membros.add(new MemberResponse(1L, "João Silva", "Desenvolvedor Sênior", "joao.silva@empresa.com", "TI"));
        membros.add(new MemberResponse(2L, "Maria Santos", "Gerente de Projetos", "maria.santos@empresa.com", "TI"));
        membros.add(new MemberResponse(3L, "Pedro Oliveira", "Analista de Sistemas", "pedro.oliveira@empresa.com", "TI"));
        membros.add(new MemberResponse(4L, "Ana Costa", "Designer UX", "ana.costa@empresa.com", "TI"));
        membros.add(new MemberResponse(5L, "Carlos Souza", "QA Analyst", "carlos.souza@empresa.com", "TI"));
        membros.add(new MemberResponse(6L, "Lucia Pereira", "Product Owner", "lucia.pereira@empresa.com", "TI"));
        membros.add(new MemberResponse(7L, "Roberto Lima", "Analista de RH", "roberto.lima@empresa.com", "RH"));
        membros.add(new MemberResponse(8L, "Fernanda Alves", "Analista Financeiro", "fernanda.alves@empresa.com", "Financeiro"));
        membros.add(new MemberResponse(9L, "Marcos Rocha", "Diretor de TI", "marcos.rocha@empresa.com", "TI"));
        membros.add(new MemberResponse(10L, "Julia Martins", "Analista de Marketing", "julia.martins@empresa.com", "Marketing"));
    }

    /**
     * Retorna a lista completa de membros disponíveis na organização.
     *
     * @return lista imutável de {@link MemberResponse} com todos os membros mockados
     */
    public List<MemberResponse> listAll() {
        return Collections.unmodifiableList(membros);
    }

    /**
     * Busca um membro específico pelo seu identificador único.
     *
     * @param id o identificador do membro a ser buscado
     * @return um {@link Optional} contendo o {@link MemberResponse} se encontrado,
     *         ou {@link Optional#empty()} se nenhum membro com o ID informado existir
     */
    public Optional<MemberResponse> findById(Long id) {
        return membros.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();
    }
}
