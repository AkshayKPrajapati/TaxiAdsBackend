# TaxiAds Backend

A Java Spring Boot backend for a taxi advertising management platform. It provides a REST API for drivers, advertisers and admins, with PostgreSQL persistence, JWT-based authentication, BCrypt password hashing and Swagger/OpenAPI documentation.

## Features

- Registration and login for **drivers**, **advertisers** and **admins** (login by email or phone number)
- JWT authentication with role-based access control (`DRIVER`, `ADVERTISER`, `ADMIN`)
- A `type` claim in each token, so a driver token cannot be used as an admin token
- BCrypt password hashing
- Auto-generated user codes (for example `Driver01`, `ADV01`, `ADM0001`)
- Vehicle number normalisation (uppercase, no spaces)
- Duplicate checks on email and phone, returning `409 Conflict`
- Admin-only endpoints for listing, status updates and deletion
- First admin created automatically on startup (`AdminSeeder`)
- Centralised error handling (`GlobalExceptionHandler`)
- Swagger/OpenAPI documentation

## Tech Stack

| Area | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot, Spring Web, Spring Data JPA |
| Security | Spring Security, JWT (JJWT 0.12.6), BCrypt |
| Database | PostgreSQL |
| Validation | Jakarta Bean Validation (`spring-boot-starter-validation`) |
| API docs | Swagger / OpenAPI |
| Build tool | Maven (wrapper included) |

## Project Structure

Base package: `com.akshay.taxiads.backend`

```
src/main/java/com/akshay/taxiads/backend
├── config        # SecurityConfig, AdminSeeder
├── controller    # DriverController, AdminController, AdvertiserController
├── dto           # Request / response objects
├── exception     # GlobalExceptionHandler
├── model         # JPA entities (Driver, Admin, Advertiser) and enums
├── repository    # Spring Data JPA repositories
├── security      # JwtService, JwtAuthFilter
└── service       # DriverService, AdminService, AdvertiserService
```

`taxiadsdb.sql` in the project root contains the database schema.

## Getting Started

### Prerequisites

- JDK 17 or later
- PostgreSQL
- Maven (or use the included `mvnw` / `mvnw.cmd`)

### 1. Clone the repository

```bash
git clone https://github.com/AkshayKPrajapati/TaxiAdsBackend.git
cd TaxiAdsBackend
```

### 2. Create the database

```sql
CREATE DATABASE taxiadsdb;
```

Tables are created automatically with `spring.jpa.hibernate.ddl-auto=update`. You can also run `taxiadsdb.sql` manually.

### 3. Configure the application

Edit `src/main/resources/application.properties`:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/taxiadsdb
spring.datasource.username=your_db_user
spring.datasource.password=your_db_password
spring.jpa.hibernate.ddl-auto=update

# Errors
server.error.include-message=always

# JWT (secret must be 32+ characters)
jwt.secret=change-me-to-a-long-random-secret-value
jwt.expiration-ms=86400000

# Default admin created on first startup
admin.email=admin@example.com
admin.phone=9999999999
admin.password=change-me
```

> **Security:** never commit real secrets. Use environment variables (for example `JWT_SECRET`, `SPRING_DATASOURCE_PASSWORD`) in any shared or production environment, and change the default admin password and `jwt.secret`.

### 4. Run the application

```bash
./mvnw spring-boot:run
```

On Windows:

```cmd
mvnw.cmd spring-boot:run
```

The API starts on `http://localhost:8080`.

## API Overview

### Drivers

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/drivers/register` | Public |
| POST | `/api/drivers/login` | Public |
| GET | `/api/drivers/me` | Logged-in driver |

### Admin

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/admin/login` | Public (admins only succeed) |
| GET | `/api/admin/drivers` | Admin |
| GET | `/api/admin/drivers/{id}` | Admin |
| GET | `/api/admin/drivers/code/{code}` | Admin |
| PATCH | `/api/admin/drivers/{id}/status` | Admin |
| DELETE | `/api/admin/drivers/{id}` | Admin |

### Advertisers

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/advertisers/register` | Public |
| POST | `/api/advertisers/login` | Public |
| GET | `/api/advertisers` | Admin |
| GET | `/api/advertisers/{id}` | Owner or admin |
| GET | `/api/advertisers/code/{code}` | Admin |
| PATCH | `/api/advertisers/{id}/status` | Admin |
| DELETE | `/api/advertisers/{id}` | Admin |

## Example Requests

**Register a driver**

```bash
curl -X POST http://localhost:8080/api/drivers/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Ravi Kumar",
    "email": "ravi@example.com",
    "phone": "9876543210",
    "password": "Password@123",
    "vehicleNumber": "BR01AB1234"
  }'
```

**Log in (email or phone)**

```bash
curl -X POST http://localhost:8080/api/drivers/login \
  -H "Content-Type: application/json" \
  -d '{"identifier": "ravi@example.com", "password": "Password@123"}'
```

**Call a protected endpoint**

```bash
curl http://localhost:8080/api/drivers/me \
  -H "Authorization: Bearer <your_jwt_token>"
```

**Admin: update a driver's status**

```bash
curl -X PATCH http://localhost:8080/api/admin/drivers/1/status \
  -H "Authorization: Bearer <admin_jwt_token>" \
  -H "Content-Type: application/json" \
  -d '{"status": "ACTIVE"}'
```

## Error Responses

| Status | Meaning |
|---|---|
| 400 | Validation failed |
| 401 | Invalid credentials or missing/invalid token |
| 403 | Authenticated but not allowed |
| 404 | Resource not found |
| 409 | Duplicate email or phone |

## Roadmap

- [ ] Vehicle, Ad and Campaign entities with admin approval flows
- [ ] Flyway migrations and `ddl-auto=validate` for production
- [ ] CORS configuration for web/mobile clients
- [ ] Restrict admin creation to `SUPER_ADMIN`
- [ ] Unit and integration tests

## Author

**Akshay Prajapati**: [@AkshayKPrajapati](https://github.com/AkshayKPrajapati)
