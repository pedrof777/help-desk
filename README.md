# Helpdesk API

API REST de chamados com prazo de SLA e autenticação JWT.

**Stack:** Java 21, Spring Boot 4, Spring Security, PostgreSQL, Flyway, Testcontainers

## Como rodar

Pré-requisitos: JDK 21 e Docker.

1. Defina a variável `JWT_SECRET` (mínimo 32 caracteres)
2. Execute `./mvnw spring-boot:run` (o banco sobe via Docker Compose)

## Usuário de teste (apenas local)

```bash
docker compose exec postgres psql -U helpdesk -d helpdesk -c "CREATE EXTENSION IF NOT EXISTS pgcrypto;"
docker compose exec postgres psql -U helpdesk -d helpdesk -c "INSERT INTO usuarios (email, senha_hash, papel) VALUES ('ana@teste.com', crypt('123456', gen_salt('bf', 10)), 'ADMIN');"
```

## Endpoints

| Método | Rota | Autenticação |
|---|---|---|
| POST | `/auth/login` | não |
| POST | `/tickets` | sim |
| GET | `/tickets?status=ABERTO` | sim |
| PATCH | `/tickets/{id}/status` | sim |

Envie o token no header `Authorization: Bearer <token>`.

## Testes

`./mvnw test` (precisa do Docker rodando)