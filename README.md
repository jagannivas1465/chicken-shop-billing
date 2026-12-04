# Chicken Shop Billing System

Multi-branch point-of-sale and billing backend for a chicken retail business.

## Stack
- Java 21, Spring Boot 3.5.7, Maven
- Spring Web, Spring Data JPA, Bean Validation
- PostgreSQL with Flyway schema migrations

## Open in IntelliJ IDEA
1. Clone this repository.
2. Open it in IntelliJ IDEA and open `backend/pom.xml` as a Maven project.
3. Set Project SDK to Java 21 and let Maven load dependencies.

## Configure hosted PostgreSQL
Create a hosted PostgreSQL database (for example, Supabase). In Supabase choose **Connect**, copy the session-pooler host, port, database, and username shown for your project.

Set these environment variables in IntelliJ: Run | Edit Configurations | Environment variables.

```
DB_URL=jdbc:postgresql://YOUR_HOST:YOUR_PORT/YOUR_DATABASE?sslmode=require
DB_USERNAME=YOUR_USERNAME
DB_PASSWORD=YOUR_DATABASE_PASSWORD
FRONTEND_ORIGIN=http://localhost:4200
```

Use the actual values from the provider dashboard. Never commit the database password.

Flyway runs the migration in `backend/src/main/resources/db/migration` at startup. Hibernate uses `ddl-auto: validate`, so it validates mappings and does not change the schema. An empty database needs no manual table creation.

## Run backend
From the backend directory:

```bash
mvn spring-boot:run
```

Health check: `GET http://localhost:8080/api/health`.

## API workflow
1. Create branches: `POST /api/branches`; list branches: `GET /api/branches`.
2. Create shared products: `POST /api/products`; list products: `GET /api/products`.
3. Add a product to a branch: `PUT /api/branches/{branchId}/products/{productId}`.
4. Read the branch catalogue and stock: `GET /api/branches/{branchId}/products`.
5. Adjust inventory: `POST /api/branches/{branchId}/inventory/adjustments`.
6. Create a sale: `POST /api/branches/{branchId}/bills`.
7. Read branch bills: `GET /api/branches/{branchId}/bills`.

The master product is shared. Selling price and stock are separate for every branch. Checkout recalculates totals on the server, locks affected stock rows, and writes bill items, stock deductions, and stock movements in one database transaction. All weights are KG.

## Current milestone boundary
This milestone delivers the branch, product master, branch catalogue, inventory adjustment, and cash/UPI/card billing APIs. It does not yet include authentication/authorization, roles and branch-user access, tax, returns/refunds, payment-gateway settlement, receipt printing, or frontend wiring. Keep this API private/local until authentication and branch access control are implemented.

## Rules
- Keep credentials out of source control.
- Never trust totals sent by the browser.
- Do not use floating-point types for money or weights.
