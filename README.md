# Portfolio API

API REST de gerenciamento de portfólio de projetos com classificação dinâmica de risco, workflow de status e mock de membros externos.

Spring Boot 3.4 + JWT + PostgreSQL.

## Stack

| Layer | Tecnologia |
|-------|-----------|
| Framework | Spring Boot 3.4.0 |
| Linguagem | Java 17 |
| Segurança | Spring Security + JWT (Auth0 java-jwt) |
| Persistência | Spring Data JPA + PostgreSQL |
| Validação | Bean Validation (JSR 380) |
| Mapeamento | MapStruct |
| Build | Maven |
| Documentação | Swagger (springdoc-openapi v3) |

## Funcionalidades

- **CRUD de projetos** — cadastro, edição, listagem e exclusão
- **Classificação de risco dinâmica** — calculada com base no valor e prazo do projeto
- **Workflow de status** — projetos transitam por fluxo de aprovacao (ANALISE → ANALISE_REALIZADA → ANALISE_APROVADA → INICIADO → PLANEJADO → EM_ANDAMENTO → ENCERRADO / CANCELADO)
- **Mock de API de membros** — retorna dados simulados de pessoa responsável via REST client
- **Relatório de portfólio** — agregado com totais e distribuição por risco/status
- **Autenticação JWT** — registro e login com BCrypt
- **Mensagens multilingue** — EN, PT-BR
- **Exception handling global** — `@ControllerAdvice`
- **Swagger/OpenAPI** — documentação interativa com metadados configuráveis

## Estrutura

```
src/main/java/com/codegroup/api/
├── configuration/       # Beans e config do Spring
├── controller/          # REST controllers
├── exceptions/          # Exception handlers globais
├── member/              # Mock Client de API de membros
├── model/               # JPA entities (Projeto, Pessoa)
├── portfolio/           # Relatório de portfólio
├── repository/          # JPA repositories
├── risk/                # Classificação dinâmica de risco
├── security/
│   ├── dto/             # Auth request/response DTOs
│   ├── jwt/             # JWT filter, token manager, properties
│   ├── mapper/          # User mapper (MapStruct)
│   ├── service/         # UserDetailsService
│   └── utils/           # Security constants
├── service/             # Business services
└── utils/               # Message accessors, enums
```

## Quick Start

### 1. Subir PostgreSQL

```bash
docker compose up -d
```

### 2. Build

```bash
mvn clean install
```

### 3. Rodar

```bash
java -jar target/portfolio-api.jar
```

## Endpoints

### Autenticação

| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/register` | Registrar usuário |
| POST | `/login` | Autenticar e obter JWT |

### Projetos (requer JWT)

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/projetos` | Listar todos os projetos |
| GET | `/projetos/{id}` | Obter projeto por ID |
| POST | `/projetos` | Criar novo projeto |
| PUT | `/projetos` | Atualizar projeto |
| DELETE | `/projetos/{id}` | Remover projeto |
| PATCH | `/projetos/{id}/status` | Avançar status no workflow |

### Relatório

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/portfolio` | Relatório agregado do portfólio |

### API Mock

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/membros` | Lista simulada de membros |

Autenticação: `Authorization: Bearer <token>`

## Classificação de Risco

O risco de cada projeto é calculado automaticamente com base em:

- **Valor do projeto** (alto ≥ R$ 500.000,00)
- **Prazo** (longo ≥ 12 meses)

Combinando os dois critérios obtém-se:

| Valor | Prazo | Risco |
|-------|-------|-------|
| Alto | Longo | **Alto** |
| Alto | Curto | **Médio** |
| Baixo | Longo | **Médio** |
| Baixo | Curto | **Baixo** |

## Workflow de Status

```
ANALISE → ANALISE_REALIZADA → ANALISE_APROVADA → INICIADO → PLANEJADO → EM_ANDAMENTO → ENCERRADO
                                            ↘ CANCELADO   ↙
```

## Swagger UI

`http://localhost:8080/swagger-ui/index.html`

## Configuração

Edite `src/main/resources/application.yml`:

```yaml
jwt:
  secretKey: sua-chave-secreta
  issuer: portfolio-api
  expirationMinute: 30

swagger:
  contact-name: Jose R Zielinski
  app-name: Portfolio de Projetos
  app-description: "Sistema de gerenciamento de portfólio"
  app-version: 1.0.0
```

## Docker

| Comando | Ambiente |
|---------|----------|
| `docker compose up -d` | PostgreSQL standalone |
| `docker compose -f docker-compose.dev.yml up` | Dev com hot reload |
| `docker compose up --build` | Produção com healthcheck |

## Licença

MIT
