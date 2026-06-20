- **Producer Microservice** — exposes RESTful endpoints to save and retrieve service requests, backed by MySQL via Spring Data JPA.
- **Consumer Microservice** — calls the Producer's endpoints using `RestTemplate` to submit and view service requests.

## Tech Stack

- Java (OpenJDK 1.8)
- Spring Boot 2.6.6
- Spring Data JPA (CRUDRepository)
- MySQL 8.0
- RestTemplate
- Maven
- Postman (for endpoint testing)

## API Endpoints (Producer — port 8090)

| Method | Endpoint | Description |
|--------|----------|--------------|
| POST | `/orders/saveService` | Save a new service request. Returns `201 CREATED` on success, `400 BAD_REQUEST` with validation errors on failure. |
| GET | `/orders/viewService` | Retrieve all service requests. Returns `200 OK` or `404 NOT_FOUND` if empty. |
| GET | `/orders/viewService{email}` | Retrieve service requests filtered by email. Returns `200 OK` or `404 NOT_FOUND`. |

## Business Logic — Cost Calculation

| Service Type | Product Category | Cost | Message |
|---|---|---|---|
| DI (Demo & Installation) | Any | Free | Product under warranty |
| RE (Repair) | R (Refrigerator) | ₹500 | Repair charge |
| RE (Repair) | T (TV) | ₹400 | Repair charge |
| RE (Repair) | H (Home AC) | ₹600 | Repair charge |
| RE (Repair) | D (Dishwasher) | ₹700 | Repair charge |

## Key Highlights

- Layered architecture separating Controller, Service, and Repository concerns
- DTO ↔ Entity conversion using `BeanUtils` for clean data transfer
- Field-level validation with descriptive error responses
- Dynamic cost calculation based on service type and product category
- All endpoints tested and verified using Postman before integration

---
*Built as part of an Accenture hands-on technical assessment.*
