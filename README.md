# TaxiAds Backend

Backend for an **in-cab taxi advertising platform**. Screens (usually tablets) are mounted on seat backs or partitions inside taxis and play short video ads to passengers during their ride. Riders are seated and attentive, so advertisers get a captive audience. Ads can be updated remotely and targeted by location or time of day.

This repository is the Spring Boot REST API that powers the platform: user management, authentication, and (as the roadmap below is built out) ad campaigns, device management, targeting, playback tracking and reporting.

## How the Platform Works

```
 Advertiser ──► uploads video ad, picks campaign, budget, targeting
      │
      ▼
   Admin ──► reviews and approves ads and campaigns
      │
      ▼
 Backend ──► schedules ads and serves a playlist to each taxi screen
      │
      ▼
 Taxi tablet ──► plays ads during rides, reports playback back
      │
      ▼
 Backend ──► analytics for advertisers, earnings for drivers
```

| Role | What they do |
|---|---|
| **Advertiser** | Registers, creates ad campaigns, uploads videos, sets budget and targeting, views performance reports |
| **Driver** | Registers, links a vehicle and a screen, earns from ads played in the cab |
| **Admin** | Approves drivers, advertisers, ads and campaigns; manages devices; monitors the platform |

## Current Status

| Module | Status |
|---|---|
| Driver registration, login, JWT auth | Done |
| Admin login, first-admin seeding, driver management | Done |
| Advertiser registration, login, management | Done (security rules still being finalised) |
| JWT filter and role-based security config | In progress |
| Ad campaigns, devices, targeting, tracking, billing | Planned (see [Future Plan](#future-plan)) |

## Features (Implemented)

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

## API Overview (Current)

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

## Error Responses

| Status | Meaning |
|---|---|
| 400 | Validation failed |
| 401 | Invalid credentials or missing/invalid token |
| 403 | Authenticated but not allowed |
| 404 | Resource not found |
| 409 | Duplicate email or phone |

---

## Future Plan

The roadmap is split into phases. Each phase delivers something usable on its own.

### Phase 1: Finish the foundation

- [ ] Verify `JwtService.generateToken(Advertiser)` is fully implemented
- [ ] Add `ADVERTISER` to the `Role` enum
- [ ] Complete the JWT filter and security config (public: register and login only; admin-only: list, get by code, status, delete; owner-or-admin: get by id)
- [ ] Restrict admin creation to `SUPER_ADMIN`
- [ ] Lowercase and trim emails consistently on register and login
- [ ] End-to-end tests for register and login by email and phone
- [ ] CORS configuration for web and mobile clients

### Phase 2: Vehicles and in-cab devices

- [ ] `Vehicle` entity linked to a driver (registration number, type, city, documents, approval status)
- [ ] `Device` entity for the tablet or screen in each cab (device code, model, screen size, OS version, last seen, status)
- [ ] Device registration and pairing with a vehicle
- [ ] Device authentication, separate from user login (device token or API key)
- [ ] Heartbeat endpoint so the platform knows which screens are online
- [ ] Admin approval flow for vehicles and devices

### Phase 3: Ads and campaigns

- [ ] `Ad` entity (title, video URL, duration, thumbnail, advertiser, approval status)
- [ ] Video upload and storage (S3-compatible object storage or similar), with file type and size limits
- [ ] `Campaign` entity (advertiser, ads, start and end date, budget, daily cap, status)
- [ ] Admin review flow: approve or reject ads and campaigns, with a reason
- [ ] Campaign lifecycle: draft, pending approval, active, paused, completed
- [ ] Short-ad rules (for example 10 to 30 second clips)

### Phase 4: Remote updates and targeting

- [ ] Playlist API that tells each screen what to play next
- [ ] Remote content updates, so ads change without touching the tablet
- [ ] **Location targeting:** city, zone, or geofence (airport, mall, business district)
- [ ] **Time-of-day targeting:** morning commute, evening rush, night, weekdays vs weekends
- [ ] Rules engine that combines location, time, campaign priority and budget pacing
- [ ] Offline support: devices download and cache the playlist, then play without a connection
- [ ] Remote device controls: refresh, restart, volume, disable

### Phase 5: Playback tracking and analytics

- [ ] Proof-of-play: devices report each ad played (ad, time, location, duration, completed or skipped)
- [ ] Batch upload of playback logs when connectivity returns
- [ ] Advertiser dashboard data: impressions, plays per campaign, reach by area and time slot
- [ ] Driver dashboard data: hours online, ads played, earnings
- [ ] Admin dashboard data: active devices, fleet health, platform totals
- [ ] CSV or PDF campaign reports

### Phase 6: Billing and payouts

- [ ] Pricing models (per play, per impression, or flat daily rate)
- [ ] Advertiser wallet or invoicing
- [ ] Payment gateway integration (for example Razorpay)
- [ ] Driver earnings calculation and payout requests
- [ ] Transaction history and GST-ready invoices

### Phase 7: Production readiness

- [ ] Flyway migrations, with `ddl-auto=validate`
- [ ] Secrets via environment variables or a secrets manager
- [ ] Docker and Docker Compose setup
- [ ] CI/CD pipeline (GitHub Actions) with automated tests
- [ ] Rate limiting and login attempt protection
- [ ] Structured logging, metrics and health checks (Spring Actuator)
- [ ] Refresh tokens and token revocation
- [ ] Unit and integration test coverage

### Ideas for Later

- Passenger interaction (QR code or tap on screen, with click-through tracking)
- Audience insights from anonymous, aggregated data only
- Emergency and public-service messages pushed to all screens
- Multi-city and multi-language support
- Real-time fleet map and live campaign monitoring
- Mobile apps for drivers and advertisers
- Admin web panel

## Contributing

This is a personal project in active development. Issues and suggestions are welcome.

## Author

**Akshay Prajapati**: [@AkshayKPrajapati](https://github.com/AkshayKPrajapati)
