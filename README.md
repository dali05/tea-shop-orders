# tea-shop-orders

![ci](https://github.com/dali05/tea-shop-orders/actions/workflows/ci.yaml/badge.svg?branch=main)

A training project for a CI/CD course. The shop, its people and its orders are invented.
Java 21, Spring Boot, PostgreSQL.

- Tests on Windows: `.\mvnw.cmd test`
- Tests on Linux: `./mvnw test`

The pipeline: test, then a person approves, then "production" (only a message here: nothing is deployed).
