# Chicken Shop Billing System

A learning project for a real-time chicken shop point-of-sale and billing application.

## Planned stack
- Java 21 and Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL
- Angular frontend
- Spring WebSocket for live dashboard updates
- Spring AI for an optional shop assistant

## Current milestone
Backend foundation and product management API.

## Run locally
1. Start PostgreSQL using Docker Compose from the project root: `docker compose up -d`.
2. Run the backend: `cd backend && mvn spring-boot:run`.
3. Check health: `GET http://localhost:8080/api/health`.

## API examples
Create product with `POST /api/products`:
```json
{
  "name": "Broiler Chicken",
  "sku": "CHK-BROILER",
  "pricePerKg": 240.00,
  "unit": "KG",
  "active": true
}
```
List products with `GET /api/products`.

## Roadmap
1. Product CRUD
2. Inventory and stock transactions
3. Billing with transaction-safe stock deduction
4. Payments and printable receipts
5. Angular POS interface
6. WebSocket live dashboard
7. Spring AI assistant

## Engineering rules
- Use `BigDecimal` for prices and measured weights.
- Calculate totals on the server; never trust client-submitted totals.
- Save bill, items, payment and stock deduction atomically in one transaction.
- Do not commit credentials, API keys, or production customer data.
