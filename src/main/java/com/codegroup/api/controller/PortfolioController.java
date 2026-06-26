package com.codegroup.api.controller;

import com.codegroup.api.dto.PortfolioSummaryResponse;
import com.codegroup.api.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST responsável pelo relatório de resumo do portfólio.
 * <p>
 * Fornece métricas consolidadas sobre todos os projetos, incluindo
 * distribuição por status, projetos em risco alto e orçamento total
 * dos projetos ativos.
 * </p>
 *
 * <p><b>Endpoint:</b></p>
 * <ul>
 *   <li>{@code GET /api/portfolio/resumo} — Resumo do portfólio</li>
 * </ul>
 *
 * @author Jose R Zielinski
 * @version 1.0
 * @see ProjectService
 * @see PortfolioSummaryResponse
 */
@RestController
@RequestMapping("/api/portfolio")
public class PortfolioController {

    private final ProjectService projectService;

    /**
     * Construtor para injeção de dependência do serviço de projetos.
     *
     * @param projectService serviço de gerenciamento de projetos
     */
    public PortfolioController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /**
     * Gera e retorna um resumo consolidado do portfólio de projetos.
     * <p>
     * O resumo inclui:
     * <ul>
     *   <li>Total de projetos (separados por status: planejados, em andamento, concluídos, cancelados)</li>
     *   <li>Total de projetos ativos classificados como alto risco</li>
     *   <li>Orçamento total dos projetos ativos (planejados + em andamento)</li>
     * </ul>
     * </p>
     *
     * @return o {@link PortfolioSummaryResponse} com as métricas do portfólio
     */
    @GetMapping("/resumo")
    public ResponseEntity<PortfolioSummaryResponse> getResumo() {
        return ResponseEntity.ok(projectService.getPortfolioSummary());
    }
}
