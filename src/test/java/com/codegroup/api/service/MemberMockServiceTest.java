package com.codegroup.api.service;

import com.codegroup.api.dto.MemberResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para o serviço mock de membros {@link MemberMockService}.
 * <p>
 * Verifica a inicialização dos dados mockados, a listagem de todos os
 * membros e a busca por ID. Como é um serviço mock (dados fixos em
 * memória), não requer mocking de dependências externas.
 * </p>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see MemberMockService
 */
class MemberMockServiceTest {

    /** Serviço mock de membros sendo testado. */
    private MemberMockService service;

    /**
     * Inicializa o serviço antes de cada teste.
     * Executa o {@code @PostConstruct} para carregar os dados mockados.
     */
    @BeforeEach
    void setUp() {
        service = new MemberMockService();
        service.init();
    }

    /**
     * Testa se a lista de membros retorna exatamente 10 membros,
     * conforme definido nos dados mockados.
     */
    @Test
    @DisplayName("Deve retornar 10 membros mockados")
    void testListAll() {
        List<MemberResponse> membros = service.listAll();
        assertEquals(10, membros.size());
    }

    /**
     * Testa a busca de um membro existente pelo ID.
     * Verifica se o membro com ID 1 é encontrado e tem o nome esperado.
     */
    @Test
    @DisplayName("Deve encontrar membro por ID existente")
    void testFindById_Existing() {
        Optional<MemberResponse> result = service.findById(1L);
        assertTrue(result.isPresent());
        assertEquals("João Silva", result.get().getNome());
    }

    /**
     * Testa a busca de um membro com ID inexistente.
     * Verifica se retorna {@link Optional#empty()}.
     */
    @Test
    @DisplayName("Deve retornar empty para ID inexistente")
    void testFindById_NotFound() {
        Optional<MemberResponse> result = service.findById(999L);
        assertFalse(result.isPresent());
    }
}
