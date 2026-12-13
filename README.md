# Wanderly Backend (Spring Boot)

API REST con JWT, roles y Swagger.

## Ejecución local

```bash
mvn spring-boot:run
# Perfil por defecto: dev (H2 en memoria)
```

Swagger: http://localhost:8080/swagger-ui.html

## Ejecución con Docker

Desde la raíz del monorepo:

```bash
docker compose up --build backend
```

O el stack completo (db + backend + frontend):

```bash
docker compose up --build
```

## Perfiles

| Perfil | Base de datos |
|--------|----------------|
| `dev` (default) | H2 en memoria |
| `prod` | PostgreSQL (`DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`) |

## Variables de entorno relevantes

- `JWT_SECRET` (≥ 32 caracteres)
- `JWT_EXPIRATION_MS` (default 3600000)
- `CORS_ORIGINS` (lista separada por comas)
- `WANDERLY_ADMIN_PASSWORD` (seed del admin)
- `SPRING_PROFILE` / `spring.profiles.active`

## Usuario inicial

- Email: `admin@wanderly.cl`
- Password: `Admin1234!` (o el valor de `WANDERLY_ADMIN_PASSWORD`)
