# 🤖AI Content Web Service

An backend service designed to automate content research, trend analysis, and content generation for business owners and content creators.

![AI-image](image/AI-image.png)

## 🛠 Technical Stack

| Component | Technology | Description |
| :--- | :--- | :--- |
| **Language** | Java 17+ | Modern Java Records & Features |
| **Framework** | Spring Boot `3.2.0` | Core Application Framework |
| **Security** | Spring Security & JJWT `0.11.5` | Stateless JWT Authentication & RBAC |
| **Persistence** | Spring Data JPA / Hibernate | ORM & Data Access |
| **Database** | PostgreSQL / H2 (In-memory) | Production / Test Datasources |
| **Migration** | Flyway | Database version control & schema migration |
| **Build Tool** | Gradle | Multi-module build management |

## 📦 Package
This project adopts a **Modular Monolith** architecture based on **Clean Architecture** principles.

```text
📦 content_web (Root)
├── 🎯 core-domain/                     # Domain & Business Layer (Core Logic)
│   ├── common/                          # Cross-domain error handling & common models
│   │   └── error/                       # CustomException, ErrorCode definitions
│   └── user/                            # User Bounded Context
│       ├── domain/                      # Pure Domain Models (Java Records: User, UserRole, UserStatus)
│       └── service/                     # Application Services & Port Interfaces
│           ├── UserService.java         # Domain logic & orchestration
│           └── UserRepository.java      # Output Port (Repository Interface)
│
├── 💾 db-core/                          # Persistence & Storage Layer (Adapters)
│   ├── BaseEntity.java                  # MappedSuperclass with auditing timestamps
│   └── user/                            # User Persistence Implementation
│       ├── UserEntity.java              # JPA Entity & Domain mapper (toDomain)
│       ├── UserJpaRepository.java       # Spring Data JPA Repository
│       └── UserCoreRepository.java      # Adapter implementing UserRepository (Port)
│
└── 🌐 core-api/                         # Presentation Layer (HTTP & Infrastructure)
    ├── AIContentApplication.java        # Spring Boot main entrypoint
    ├── config/                          # Infrastructure & Framework Configurations
    │   ├── jwt/                         # JWT token provider, properties & payload
    │   ├── security/                    # Spring Security & JwtAuthenticationFilter
    │   └── web/                         # WebMvcConfigurer & CurrentUserArgumentResolver
    └── controller/                      # REST API Endpoints
        ├── HealthController.java        # Health check endpoint
        ├── user/                        # User REST Controllers
        └── advice/                      # Global exception handling & standard API responses
```
## 🌐Architecture System
![architecture](image/architecture.png)

## Channel API

Channel management is scoped to the authenticated user. Both resources currently
support Facebook fanpages only; the platform is stored and returned as `FANPAGE`.
Deleting a channel is a soft delete. Each owner may only use a channel URL once
per resource, and duplicate URLs return `409 Conflict`.

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `POST` | `/api/v1/channels` | Add one of the user's own channels |
| `GET` | `/api/v1/channels` | List the user's own non-deleted channels |
| `PUT` | `/api/v1/channels/{id}` | Update an owned channel |
| `DELETE` | `/api/v1/channels/{id}` | Soft-delete an owned channel |
| `POST` | `/api/v1/followed-channels` | Add a channel to follow |
| `GET` | `/api/v1/followed-channels` | List followed channels |
| `PUT` | `/api/v1/followed-channels/{id}` | Update a followed channel |
| `DELETE` | `/api/v1/followed-channels/{id}` | Soft-delete a followed channel |

Create/update requests use `channelUrl`, `displayName`, and `isActive`.
`channelUrl` must be a valid HTTPS URL. Followed channel responses additionally
include `lastFetchedAt`, which starts as `null`; the fetch integration can record
successful collection through `FollowedChannelService.recordFetchCompleted`.

The Flyway migration creates `channels` and `followed_channels` with a foreign
key to `users`, a per-user unique constraint on `channel_url`, and a check that
the current platform is `FANPAGE`. Both tables keep soft-deleted rows and index
by `user_id`/`status`; the followed-channel table also stores `last_fetched_at`.
All reads and mutations are scoped by the authenticated `user_id`.

##  🧱 ERD

