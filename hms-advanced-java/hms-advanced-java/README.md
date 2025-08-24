# Hospital Management System (Advanced Java)

A Spring Boot RESTful API for managing hospital operations: patients, doctors, appointments, medical records, and billing.

## Tech
- Java 17, Spring Boot 3 (Web, JPA, Security)
- H2 in-memory DB (default) for quick start
- OpenAPI/Swagger UI
- Optional MySQL profile

## Run (Quick Start)
```bash
cd hms-advanced-java
mvn spring-boot:run
```
Open Swagger UI: `http://localhost:8080/swagger-ui/index.html`

### Authentication (HTTP Basic)
Use one of the seeded users:
- admin / admin123 (ROLE_ADMIN)
- dr.jones / doc123 (ROLE_DOCTOR)
- reception1 / rec123 (ROLE_RECEPTIONIST)
- patient1 / pat123 (ROLE_PATIENT)

> Demo uses NoOpPasswordEncoder. For production switch to BCryptPasswordEncoder and store hashed passwords.

## Example API Calls
- GET `/api/patients` (auth required)
- POST `/api/patients` with JSON body to create a patient
- POST `/api/appointments?patientId=1&doctorId=1&dateTime=2025-08-25T10:30:00`
- PUT `/api/appointments/{id}/status?status=COMPLETED`
- POST `/api/records?patientId=1&doctorId=1&diagnosis=Flu&prescription=Rest`
- POST `/api/billing?patientId=1&totalAmount=1200.50`
- PUT `/api/billing/{id}/pay`

## Switch to MySQL
Create `src/main/resources/application-mysql.properties` with your credentials (see `application.properties`) and run:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Notes
- Role-based authorization is enforced in `SecurityConfig`.
- H2 console available at `/h2-console`.
- Entities are in `com.hms` package; repositories under `com.hms.repo`; controllers under `com.hms.controller`.
