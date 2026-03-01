# Property Market Analysis Backend

Spring Boot backend for the Housing Insights Portal. Provides aggregate market statistics, paginated/filtered property listings, what-if analysis via the ML model, and CSV/PDF data export.

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/api/market/statistics` | Aggregate stats (cached 5 min) |
| `GET` | `/api/market/properties` | Paginated property listing with filters |
| `POST` | `/api/market/what-if` | What-if analysis |
| `GET` | `/api/market/export/csv` | CSV export |
| `GET` | `/api/market/export/pdf` | PDF export |
| `GET` | `/api/market/model-info` | ML model metadata |
| `GET` | `/health` | Health check |
| `GET` | `/swagger-ui.html` | Swagger documentation |

## Prerequisites

- Java 21
- Maven 3.9+
- Task 1 ML Model API running on `http://localhost:8000`

## Local Setup

```bash
mvn spring-boot:run
```

Uses SQLite by default (local profile). Flyway creates tables and seeds 50 properties on startup.

## Environment Variables

| Variable | Default | Description |
|----------|---------|-------------|
| `ML_MODEL_URL` | `http://localhost:8000` | ML model API base URL |
| `SPRING_PROFILES_ACTIVE` | `local` | `local` (SQLite) or `prod` (PostgreSQL) |
| `DATABASE_URL` | `jdbc:postgresql://...` | PostgreSQL URL (prod only) |
| `DB_USERNAME` | `postgres` | DB user (prod only) |
| `DB_PASSWORD` | `postgres` | DB password (prod only) |
| `ALLOWED_ORIGINS` | `http://localhost:3000` | CORS origins |

## Docker

```bash
docker build -t property-market-analysis-backend .
docker run -p 8002:8002 -e ML_MODEL_URL=http://host.docker.internal:8000 property-market-analysis-backend
```

## Tests

```bash
mvn test
```
