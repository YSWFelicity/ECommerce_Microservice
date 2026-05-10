# CLAUDE.md

Guidance for Claude Code when working in this repository.

## Project Overview

`spzx-parent` is a Maven multi-module Spring Cloud microservices project (Spring Boot 3.0.5, Java 17). It implements an e-commerce system with an admin backend (`spzx-manager`), an API gateway (`spzx-service-gateway`), and four business microservices (`service-product`, `service-user`, `service-cart`, `service-sms`). Service discovery is via Nacos; persistence is MySQL + Redis; object storage is MinIO. Base package: `com.atguigu.spzx`.

## Module Map

| Module | Type | Purpose |
| --- | --- | --- |
| `spzx-common/common-util` | jar | Generic utility classes |
| `spzx-common/common-service` | jar | Shared service-layer code (interceptors, exception handling, etc.) |
| `spzx-common/common-log` | jar | Logging / audit support |
| `spzx-model` | jar | Shared POJOs / DTOs / entities |
| `spzx-manager` | Spring Boot app | Admin backend (MyBatis), port 8502 |
| `spzx-service-gateway` | Spring Boot app (reactive) | Spring Cloud Gateway, port 8888 |
| `spzx-service/service-product` | Spring Boot app (MyBatis-Plus) | Product catalog, port 8511 |
| `spzx-service/service-sms` | Spring Boot app | SMS / messaging, port 8521 |
| `spzx-service/service-user` | Spring Boot app (MyBatis-Plus) | User accounts, port 8531 |
| `spzx-service/service-cart` | Spring Boot app (MyBatis-Plus) | Shopping cart, port 8541 |
| `spzx-service-client/service-product-client` | jar | Feign client interfaces for product service |

`spzx-manager` uses **MyBatis** (with explicit XML mappers under `src/main/resources/mapper/`), while modules under `spzx-service` use **MyBatis-Plus**. Don't conflate the two when adding code.

## Common Commands

Run from the repository root unless otherwise noted.

```bash
# Full build, skipping tests
mvn clean install -DskipTests

# Build a single module + its required deps
mvn -pl spzx-manager -am clean package -DskipTests
mvn -pl spzx-service/service-product -am clean package -DskipTests

# Run a module via Spring Boot plugin
mvn -pl spzx-manager spring-boot:run
mvn -pl spzx-service-gateway spring-boot:run
mvn -pl spzx-service/service-product spring-boot:run

# Run tests for one module
mvn -pl spzx-manager test
```

There are six `*Application.java` entry points — one per runnable module. Find them with:

```bash
find . -name "*Application.java" -not -path "*/target/*"
```

## Configuration

- Each runnable module has `src/main/resources/application.yml` (activates the `dev` profile) and `application-dev.yml` (environment specifics).
- Default dev settings point at `192.168.239.134` for MySQL (`db_spzx`), Redis (port `6389`), MinIO, and Nacos (`8848`). Treat these values as placeholders; do not assume they reflect the user's local environment.
- Gateway routes live in `spzx-service-gateway/src/main/resources/application-dev.yml` under `spring.cloud.gateway.routes`. Order matters: `/api/user/sms/**` must be matched before `/api/user/**`.

## Conventions

- **Java 17**, UTF-8 source encoding (declared in every `pom.xml`).
- Package layout per service: `controller`, `service`/`service.impl`, `mapper`, `config`, `handler`. Manager additionally has `mapper/xml` mappers under `resources/mapper/`.
- Lombok is on the classpath everywhere — prefer `@Data`, `@RequiredArgsConstructor`, `@Slf4j` over hand-written boilerplate.
- Dependency versions are centralised in `spzx-parent/pom.xml` `<dependencyManagement>`. Add new versions there rather than pinning per-module.
- Knife4j (OpenAPI 3) is wired into `spzx-manager` via `Knife4jConfig`; UI at `/doc.html`.

## Things to Watch Out For

- `pom.xml` has a large block of commented-out `<dependencies>` above `<dependencyManagement>` — leave it alone unless explicitly asked; it's intentional reference material.
- Credentials in `application-dev.yml` (`root/123456`, `admin/admin123456`) are committed dev defaults. Never assume they should be reused or "fixed"; flag them only if the user is preparing for a non-dev deployment.
- The `spzx-service` parent pom adds `mybatis-plus-boot-starter` to all of its children; the `spzx-manager` module deliberately uses plain MyBatis instead. Don't add MyBatis-Plus annotations/types to manager code.
- The gateway runs as a **reactive** Spring app (`spring.main.web-application-type: reactive`). Do not introduce servlet-stack (`spring-boot-starter-web`) dependencies into it.

## When Making Changes

- Prefer editing existing files over creating new ones; this codebase already has the standard Spring layout.
- After modifying a shared module (`spzx-model`, `spzx-common/*`, `spzx-service-client/*`), rebuild it with `mvn -pl <module> -am install` so dependent services pick up the changes.
- Don't add a README or other docs unless the user asks.
