# AssetFlow Backend

Enterprise Asset & Resource Management System — Spring Boot backend scaffold.

## Stack

| Layer        | Technology              |
|--------------|-------------------------|
| Runtime      | Java 21                 |
| Framework    | Spring Boot 3.4         |
| Build        | Maven                   |
| Persistence  | Spring Data JPA         |
| Security     | Spring Security         |
| Database     | PostgreSQL              |

## Architecture

The project follows a **layered (modular monolith)** architecture. Each business
domain is a top-level package under `com.assetflow`, with internal layers that
enforce separation of concerns:

```
Presentation  →  controller   (to be added per domain)
Application   →  service
Persistence   →  repository
Contracts     →  dto
```

Cross-cutting concerns live in dedicated infrastructure packages and are shared
across all domains.

## Package Structure

```
com.assetflow
├── AssetFlowApplication.java
│
├── auth/                  Authentication lifecycle (login, tokens, passwords)
│   ├── service/
│   ├── repository/
│   └── dto/
│
├── security/              Spring Security filters, JWT, authorization rules
├── config/                Application beans (JPA, Web, OpenAPI, async, cache)
├── common/                Shared building blocks
│   ├── constant/
│   ├── dto/
│   ├── response/
│   └── util/
├── exception/             Domain exceptions and global error handler
│
├── user/                  Employee and system-user management
├── department/            Organizational hierarchy and cost centers
├── asset/                 Asset registration, lifecycle, and disposal
├── allocation/            Asset assignment and custody tracking
├── booking/               Resource reservations and scheduling
├── maintenance/           Work orders and preventive maintenance
├── audit/                 Immutable change logs and compliance records
├── report/                Aggregated exports and scheduled reports
├── dashboard/             KPI widgets and executive summaries
└── notification/          Email, in-app, and push notifications
```

Each domain module (`user` through `notification`) contains:

| Sub-package  | Responsibility                                      |
|--------------|-----------------------------------------------------|
| `service`    | Business orchestration and transaction boundaries   |
| `repository` | Spring Data JPA data-access interfaces              |
| `dto`        | API request/response contracts                      |

## Package Purposes

### Infrastructure

| Package       | Purpose |
|---------------|---------|
| `auth`        | Credential validation, token issuance, password reset, and session lifecycle. Works with `security` but owns authentication *flows*. |
| `security`    | Filter chains, JWT parsing, role/permission enforcement, CORS, and method-level `@PreAuthorize` configuration. |
| `config`      | Centralized `@Configuration` classes so domain modules remain framework-agnostic. |
| `common`      | Reusable constants, pagination models, API envelopes, and stateless utilities. |
| `exception`   | Typed exceptions, error codes, and `@RestControllerAdvice` global handler. |

### Business Domains

| Package          | Purpose |
|------------------|---------|
| `user`           | CRUD and lifecycle for employees and system accounts; role assignment. |
| `department`     | Department trees, cost-center mapping, and ownership boundaries. |
| `asset`          | Core asset registry — categories, serial numbers, depreciation, status. |
| `allocation`     | Assigning assets to users/departments; transfer and return workflows. |
| `booking`        | Time-based reservations for shared resources; conflict detection. |
| `maintenance`    | Service requests, PM schedules, vendor work, and repair history. |
| `audit`          | Who changed what and when — immutable audit trail for compliance. |
| `report`         | Read-heavy aggregations, CSV/PDF exports, scheduled report jobs. |
| `dashboard`      | Real-time KPIs and role-based summary views for the UI. |
| `notification`   | Outbound alerts triggered by domain events (allocation, maintenance, etc.). |

## Conventions

- **Naming**: Packages are lowercase singular nouns (`asset`, not `assets`).
- **Dependencies flow inward**: `controller → service → repository`. Domains must not depend on each other directly; use events or shared services in `common` when coordination is needed.
- **No circular references**: `security` and `config` may depend on `common`; domain modules may depend on `common`, `exception`, and `security` interfaces — never the reverse.
- **Entities**: Will live in a future `model` or `entity` sub-package within each domain when implemented.

## Running Locally

```bash
cd backend
./mvnw spring-boot:run
```

Requires a running PostgreSQL instance configured in `application.properties`.
