# Construction Workforce Management System - Backend

- **Project name:** Construction Workforce Management System (Backend API)
- **Names:** Rubagumya Alain
- **Student ID:** 22967
- **Course:** INSY 8322 Web Technology and Internet (AUCA), mid-term project

Spring Boot + Spring Data JPA + PostgreSQL REST API for managing laborers, engineers, work categories, sites, assignments and work reports.

## Prerequisites

- Java 17+
- Maven 3.9+ (or use the included Maven wrapper)
- PostgreSQL

## Steps to run the API

1. Clone the repository:

   ```bash
   git clone https://github.com/RubagumyaAlain/construction-workforce-management-system-backend.git
   cd construction-workforce-management-system-backend
   ```

2. Create a PostgreSQL database named `Midterm-project`.
3. Edit `src/main/resources/application.properties` if your PostgreSQL credentials differ (default user `postgres`, password `root`).
4. Start the API:

   ```bash
   ./mvnw spring-boot:run          # Linux / macOS
   mvnw.cmd spring-boot:run        # Windows
   ```

   Tables are created automatically (`spring.jpa.hibernate.ddl-auto=update`).
5. The API is available at `http://localhost:8083`.

## Run the tests

```bash
./mvnw test
```

## Configuration

- `server.port=8083`
- `spring.datasource.*` - database connection
- `app.cors.allowed-origins` - allowed frontend origins

## Endpoints

| Resource | Base path | CRUD |
|---|---|---|
| Work categories | `/api/work-categories` | `save`, `all`, `{id}`, `update/{id}`, `delete/{id}` |
| Sites | `/api/sites` | same |
| Engineers | `/api/engineers` | same |
| Laborers | `/api/laborers` | same |
| Assignments | `/api/assignments` | same |
| Work reports | `/api/work-reports` | `save?assignmentId=`, `all`, `{id}`, `delete/{id}` |

| ID | Endpoint |
|---|---|
| B1 | `GET /api/laborers/by-province?province=` |
| B2 | `GET /api/assignments/by-status?status=` |
| B3 | `GET /api/assignments/between?start=&end=` |
| C1 | `GET /api/engineers/by-work-category?name=` |
| C2 | `GET /api/sites/free` |
| C3 | `GET /api/work-categories/unused` |
| C4 | `GET /api/laborers/of-engineer/{engineerId}` |
| D1 | `POST /api/assignments/save` |
| D2 | `PATCH /api/assignments/{id}/status?status=` |
| D3 | `PUT /api/engineers/{engineerId}/work-categories/{workCategoryId}` |
| D4 | `PATCH /api/engineers/{engineerId}/site?siteNumber=` |
| E1 | `POST /api/work-reports/save?assignmentId=` |
| E2 | `GET /api/work-reports/laborer/{workerNumber}` |
| E3 | `DELETE /api/work-reports/delete/{id}` and `DELETE /api/assignments/delete/{id}` |
| F1 | `GET /api/assignments/stats/by-status` |

Sample requests are in `BRUNO_REQUESTS.md`.
