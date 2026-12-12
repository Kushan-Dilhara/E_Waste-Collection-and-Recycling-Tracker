# E-Waste Collection & Recycling Tracker - Group 25

PUSL2109 Advanced Software Engineering. Spring Boot microservices with an API Gateway and Eureka service discovery.

## Services

| Service | Folder | Port | Database | Owner |
|---|---|---|---|---|
| Eureka server (service discovery) | `eureka-server` | 8761 | - | shared |
| API Gateway (single entry point) | `api-gateway` | 8080 | - | shared |
| User Service | `user-service` | 8081 | `ewaste_users` | Member 1 |
| Device Registry Service | `device-service` | 8082 | `ewaste_devices` | Member 2 |
| Collection Scheduling Service | `collection-service` | 8083 | `ewaste_collections` | Member 3 |
| Recycler & Facility Service | `recycler-service` | 8084 | `ewaste_recyclers` | Member 4 |
| Tracking & Chain-of-Custody Service | `tracking-service` | 8085 | `ewaste_tracking` | Member 5 |
| Rewards & Impact Service | `rewards-service` | 8086 | `ewaste_rewards` | Member 6 |

## Tech stack
Java 17+ (JDK 21 recommended) · Spring Boot 3.4.5 · Spring Cloud 2024.0.1 (Gateway, Netflix Eureka, OpenFeign) ·
Spring Data JPA · MySQL 8 · Bean Validation · springdoc-openapi (Swagger UI).

## Run order
1. MySQL running (user `root`, password `root`, or set `DB_PASSWORD`)
2. `eureka-server` -> wait until it has started, open http://localhost:8761
3. The microservices you need (each one appears on the Eureka dashboard after ~30 seconds)
4. `api-gateway`

## URLs
- Eureka dashboard: http://localhost:8761
- Gateway: http://localhost:8080/api/...
- Swagger UI for a service: http://localhost:<port>/swagger-ui.html (e.g. http://localhost:8081/swagger-ui.html)
- Postman collection: `postman/ewaste-tracker.postman_collection.json`

## Project structure (every microservice)
```
src/main/java/com/ewaste/<service>/
  controller/   HTTP endpoints only, no business logic
  service/      interface + implementation, business rules
  repository/   Spring Data JPA interfaces
  model/        @Entity classes and enums
  dto/          request/response records with validation
  client/       Feign clients for calling other services
  exception/    custom exceptions + GlobalExceptionHandler
  common/       BaseEntity (id, createdAt, updatedAt)
```
`user-service` is the complete reference implementation. Every other service has a `TODO.md` describing what to build.
