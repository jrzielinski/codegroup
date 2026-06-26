package com.codegroup.api.controller;

import com.codegroup.api.dto.MemberResponse;
import com.codegroup.api.service.MemberMockService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador REST que expõe os dados do serviço mock de membros.
 * <p>
 * Este endpoint é público (não requer autenticação) e simula uma API
 * externa de consulta de membros da organização. Em ambiente de produção,
 * este controlador deve ser substituído por uma integração real com o
 * sistema de RH ou diretório corporativo.
 * </p>
 *
 * <p><b>Endpoints:</b></p>
 * <ul>
 *   <li>{@code GET /api/membros} — Listar todos os membros disponíveis</li>
 *   <li>{@code GET /api/membros/{id}} — Buscar membro por ID</li>
 * </ul>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see MemberMockService
 * @see MemberResponse
 */
@RestController
@RequestMapping("/api/membros")
public class MemberController {

    private final MemberMockService memberMockService;

    /**
     * Construtor para injeção de dependência do serviço mock de membros.
     *
     * @param memberMockService serviço mock de membros
     */
    public MemberController(MemberMockService memberMockService) {
        this.memberMockService = memberMockService;
    }

    /**
     * Retorna a lista de todos os membros disponíveis na organização.
     *
     * @return lista de {@link MemberResponse} com todos os membros mockados
     */
    @GetMapping
    public ResponseEntity<List<MemberResponse>> listAll() {
        return ResponseEntity.ok(memberMockService.listAll());
    }

    /**
     * Busca um membro específico pelo seu identificador único.
     *
     * @param id o identificador do membro
     * @return o {@link MemberResponse} do membro encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(memberMockService.findById(id)
                .orElseThrow(() -> new RuntimeException("Membro não encontrado: " + id)));
    }
}
