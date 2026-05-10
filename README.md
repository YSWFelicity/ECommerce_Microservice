# spzx-parent

A Spring Cloud microservices e-commerce platform built with Spring Boot 3 and Java 17. It provides an admin management backend, a customer-facing API gateway, and a set of business microservices (product, user, cart, SMS) registered with Nacos.

## Tech Stack

- **Java 17**, **Maven** (multi-module)
- **Spring Boot** 3.0.5
- **Spring Cloud** 2022.0.2 + **Spring Cloud Alibaba** 2022.0.0.0-RC2 (Nacos discovery, Spring Cloud Gateway)
- **MyBatis** 3.0.1 (manager) / **MyBatis-Plus** 3.5.3.1 (services)
- **MySQL** 8.0, **Redis**, **MinIO** (object storage)
- **Knife4j** (OpenAPI 3) for API docs
- **EasyExcel**, **Hutool**, **Joda-Time**, **Lombok**, **PageHelper**, **Alipay SDK**

## Module Layout

```
spzx-parent
├── spzx-common              # Shared libraries
│   ├── common-util          # Generic utilities
│   ├── common-service       # Shared service-layer code (filters, exceptions, etc.)
│   └── common-log           # Logging / audit support
├── spzx-model               # POJOs, DTOs, VOs, entities shared across modules
├── spzx-manager             # Admin backend (monolithic) — port 8502
├── spzx-service             # Business microservices
│   ├── service-product      # Product catalog        — port 8511
│   ├── service-sms          # SMS / messaging        — port 8521
│   ├── service-user         # User accounts          — port 8531
│   └── service-cart         # Shopping cart          — port 8541
├── spzx-service-client      # Feign clients for inter-service calls
│   └── service-product-client
└── spzx-service-gateway     # API gateway (Spring Cloud Gateway) — port 8888
```

## Architecture

```
                 ┌──────────────────────┐
  Browser / App ─►   spzx-service-gateway  (8888, Nacos client)
                 └──────────┬───────────┘
                            │  routes /api/product, /api/user, /api/user/sms, /api/user/cart
              ┌─────────────┼─────────────┬─────────────┐
              ▼             ▼             ▼             ▼
        service-product  service-user  service-sms  service-cart
              │             │             │             │
              └────── MySQL · Redis · MinIO · Nacos ─────┘

        spzx-manager (admin) ── MySQL · Redis · MinIO  (separate entry point)
```

## Prerequisites

Before running locally you need:

- JDK 17
- Maven 3.6+
- MySQL 8.0 with database `db_spzx`
- Redis (the configs use port `6389` with password `123456`)
- MinIO (endpoint configurable; defaults expect `admin` / `admin123456`, bucket `spzx`)
- Nacos 2.x for service registration & discovery

> The default `application-dev.yml` files point at `192.168.239.134`. Update host/port/credentials to match your environment before running.

## Build

From the project root:

```bash
# Build everything, skipping tests
mvn clean install -DskipTests

# Build a single module (and its dependencies)
mvn -pl spzx-manager -am clean package -DskipTests
```

## Run

Start the dependent services (MySQL, Redis, MinIO, Nacos), then launch each Spring Boot module independently. Each one has its own `*Application.java`:

| Module                | Main class                  | Port |
| --------------------- | --------------------------- | ---- |
| spzx-manager          | `SpzxManagerApplication`    | 8502 |
| spzx-service-gateway  | `SpzxGatewayApplication`    | 8888 |
| service-product       | `SpzxProductApplication`    | 8511 |
| service-sms           | `SpzxSmsApplication`        | 8521 |
| service-user          | `SpzxUserApplication`       | 8531 |
| service-cart          | `SpzxCartApplication`       | 8541 |

Run from your IDE, or:

```bash
mvn -pl spzx-manager spring-boot:run
mvn -pl spzx-service-gateway spring-boot:run
mvn -pl spzx-service/service-product spring-boot:run
# ...etc.
```

## Configuration

Each runnable module ships an `application.yml` that activates the `dev` profile and an `application-dev.yml` with environment-specific settings (datasource, Redis, Nacos, MinIO, route table, etc.). Review and update these per environment — do **not** commit production credentials.

## API Documentation

`spzx-manager` integrates Knife4j (OpenAPI 3). After starting it, visit:

```
http://localhost:8502/doc.html
```

## Notes

- This is a learning/practice codebase (package prefix `com.atguigu.spzx`).
- All hard-coded IPs and credentials in `application-dev.yml` are development defaults and must be replaced for any real deployment.
