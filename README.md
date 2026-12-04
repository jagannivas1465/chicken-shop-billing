# Chicken Shop Billing System

A real-time point-of-sale and billing application for a chicken retail shop.

## Stack
- Java 21, Spring Boot 3.5.7
- Spring Web, Spring Data JPA, Bean Validation
- PostgreSQL
- Angular frontend (next milestone)
- Spring WebSocket (live dashboard milestone)
- Spring AI (optional assistant milestone)

## Current milestone
Backend foundation: health check and Product CRUD APIs.

## Run locally
1. From this folder, start PostgreSQL: `docker compose up -d`.
2. Run the backend: `cd backend && mvn spring-boot:run`.
3. Health check: `GET http://localhost:8080/api/health`.

## Create a product
`POST http://localhost:8080/api/products`
```json
{
  "name": "Broiler Chicken",
  "sku": "CHK-BROILER",
  "pricePerKg": 240.00,
  "unit": "KG",
  "active": true
}
```

List products: `GET /api/products`.

## Roadmap
1. Product and category management
2. Inventory and stock transactions
3. Bill creation with transaction-safe stock deduction
4. Payments and printable receipts
5. Angular POS interface
6. WebSocket live dashboard
7. Spring AI shop assistant

## Engineering rules
- Use `BigDecimal` for prices and measured weights.
- Recalculate payable totals on the server; never trust totals from the browser.
- Save bill, bill items, payment and stock deduction atomically in one database transaction.
- Do not commit credentials, API keys or production customer data.
