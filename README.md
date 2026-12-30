# tea-shop-orders

![ci](https://github.com/dali05/tea-shop-orders/actions/workflows/ci.yaml/badge.svg?branch=main)

A training project for a CI/CD course. The shop, its people and its orders are invented.
Java 21, Spring Boot, PostgreSQL.

- Tests on Windows: `.\mvnw.cmd test`
- Tests on Linux: `./mvnw test`
- Tests with a real database (PostgreSQL on localhost:5432, variable `DB_PASSWORD`): `./mvnw verify`

| Address | What |
|---|---|
| `/quote?quantity=3&unit=999` | what the customer pays, in cents: total, delivery, toPay (2997, 0, 2997) |
| `/version` | the commit of the image that answers |
| `/orders` | the orders in the database |

The pipeline: `.github/workflows/ci.yaml`. The scripts that it calls: `ci/`.
The deployment (chart, values, runner) lives in another project: `tea-shop-deploy`.
