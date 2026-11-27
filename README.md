# AutoMotors Backend (`automotora-backend`)

API REST con Spring Boot 3, Spring Security + JWT (access + refresh), JPA y MySQL.

## Ejecutar

| Modo | Comando | Base de datos |
|---|---|---|
| Desarrollo | `mvn spring-boot:run` | H2 en memoria (se recarga con datos de prueba) |
| Con Docker | `docker compose up -d --build` | MySQL 8.4 persistente (puerto 3307 en tu PC) |
| Produccion manual | `SPRING_PROFILES_ACTIVE=prod DB_URL=... DB_USERNAME=... DB_PASSWORD=... JWT_SECRET=... mvn spring-boot:run` | MySQL |

- API: `http://localhost:8080/api/v1`
- Swagger UI: `http://localhost:8080/swagger-ui.html` (login en `POST /api/v1/auth/login`, copiar `token` y pulsar **Authorize**)
- Tests: `mvn clean test`

## Usuarios de prueba (DataSeeder)

| Rol | Correo | Clave |
|---|---|---|
| ADMINISTRADOR | admin@duoc.cl | admin123 |
| VENDEDOR | vendedor@duoc.cl | vendedor123 |
| CLIENTE | cliente@duoc.cl | cliente123 |

## Seguridad

- `POST /auth/login` entrega `token` (access, 15 min) y `refreshToken` (7 dias).
- `POST /auth/refresh` con `{ "refreshToken": "..." }` entrega un par nuevo.
- Permisos: ADMINISTRADOR acceso total; VENDEDOR solo lee productos y boletas; CLIENTE compra y ve sus propias boletas.
