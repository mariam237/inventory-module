# Inventory Module - Dealers & Vehicles

## Overview
This project implements a **multi-tenant Inventory module** for managing **dealers** and their **vehicles**, built with **Java 17**, **Spring Boot 3**, and follows **Clean Architecture principles**.

Key features:
- Tenant isolation via `X-Tenant-Id` header
- CRUD operations for Dealers and Vehicles
- Vehicle filtering by model, status, and price range
- Pagination and sorting
- Admin endpoint for counting dealers by subscription (`GLOBAL_ADMIN` only)
- DTO, Mapper, Service, Repository, Controller separation

---

## Technologies
- Java 17
- Spring Boot 3
- Spring Data JPA
- H2 (in-memory database, can be replaced with MySQL/Postgres)
- Maven
- Lombok

---

## Project Structure
src/
└─ main/java/com/example/inventory/
├─ controller/ # REST controllers
├─ service/ # Service layer
├─ repository/ # JPA Repositories
├─ domain/ # Entities & Enums
├─ dto/ # Data Transfer Objects
├─ mapper/ # Entity ↔ DTO mappers
├─ specification/ # Vehicle filters
└─ tenant/ # Tenant context & filter


## Running the Project

### Prerequisites
- Java 17
- Maven
- (Optional) Postman or REST client

### Steps
## Clone the repository:
git clone https://github.com/YOUR_USERNAME/inventory-module.git
cd inventory-module

## Build the project
mvn clean install

## Run the application
mvn spring-boot:run
Application starts on: http://localhost:8080


## API Endpoints
### Dealers
POST /dealers → Create a dealer
GET /dealers/{id} → Get dealer by ID
GET /dealers → List dealers (supports pagination & sorting)
PATCH /dealers/{id} → Update dealer
DELETE /dealers/{id} → Delete dealer

### Vehicles
POST /vehicles → Create vehicle
GET /vehicles/{id} → Get vehicle by ID
GET /vehicles → List vehicles with filters (model, status, priceMin, priceMax) and pagination
PATCH /vehicles/{id} → Update vehicle
DELETE /vehicles/{id} → Delete vehicle
GET /vehicles?subscription=PREMIUM → Vehicles of PREMIUM dealers (tenant-scoped)

#### Admin
GET /admin/dealers/countBySubscription → Returns count of dealers by subscription type
Requires header: X-Role: GLOBAL_ADMIN
Response example:
{
  "BASIC": 2,
  "PREMIUM": 3
}
## Tenant & Security
Tenant isolation enforced via X-Tenant-Id header
Cross-tenant access blocked → 403
Missing X-Tenant-Id → 400
Admin endpoint bypasses tenant filter but requires GLOBAL_ADMIN
Example Request Headers
X-Tenant-Id: t1
X-Role: GLOBAL_ADMIN   (only for admin endpoint)
Content-Type: application/json

### Notes
In-memory H2 database used by default; can be replaced with MySQL/Postgres
Clean architecture ensures separation of concerns and easy maintainability
DTOs and Mappers prevent exposing entities directly
