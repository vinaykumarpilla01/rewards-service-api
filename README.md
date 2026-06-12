# Rewards API

A Spring Boot REST API that calculates customer reward points based on transactions from the last 3 months.

---

## Features

* Calculate reward points per customer
* Monthly reward aggregation
* Total reward points calculation
* Fetch rewards for all customers or a single customer
* RESTful API design
* Global exception handling
* H2 in-memory database with seed data
* Configurable months window via `application.yml`

---

## Tech Stack

* Java 17
* Spring Boot 3
* Spring Data JPA
* H2 Database
* Lombok
* JUnit 5
* Mockito
* Swagger / OpenAPI 3 (SpringDoc)

---

## Reward Calculation Logic

* **2 points** for every dollar spent over $100
* **1 point** for every dollar spent between $50 and $100
* **0 points** for amounts less than or equal to $50

**Example:** $120 purchase → (20 × 2) + (50 × 1) = **90 points**

---

## Sample Data

File: `src/main/resources/data.sql`

```sql
-- Customers
INSERT INTO customers (id, name) VALUES (1, 'Alice Johnson');
INSERT INTO customers (id, name) VALUES (2, 'Bob Smith');
INSERT INTO customers (id, name) VALUES (3, 'Carol Lee');

-- Reward Transactions
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (1, 120.00, '2026-01-05');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (1, 75.50,  '2026-02-10');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (2, 200.00, '2026-03-15');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (3, 99.99,  '2026-04-20');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (2, 130.00, '2026-05-12');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (1, 45.00,  '2026-06-01');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (3, 250.00, '2026-01-22');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (2, 60.00,  '2026-03-30');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (1, 300.00, '2026-05-25');
```

---

## Configuration

File: `src/main/resources/application.yml`

```yaml
rewards:
  monthsToConsider: 3
```

The number of months to look back for transactions is configurable. Defaults to `3` if not set.

---

## How to Run

```
mvn spring-boot:run
```

The app starts at `http://localhost:8080`  
H2 Console available at `http://localhost:8080/h2-console`  
Swagger UI available at `http://localhost:8080/swagger-ui.html`

---

## API Endpoints

### Get rewards for a single customer

```
GET /api/rewards/{customerId}
```

Example:

```
http://localhost:8080/api/rewards/1
```

| Response Code | Description |
|---|---|
| 200 | Rewards calculated successfully |
| 404 | Customer not found |
| 500 | Internal server error |

### Sample Response

```json
{
  "customerId": 1,
  "monthlyPoints": {
    "MAY": 450,
    "JUNE": 0
  },
  "totalPoints": 450
}
```

---

### Get rewards for all customers

```
GET /api/rewards/all
```

Example:

```
http://localhost:8080/api/rewards/all
```

| Response Code | Description |
|---|---|
| 200 | Rewards for all customers retrieved successfully |
| 500 | Internal server error |

### Sample Response

```json
[
  {
    "customerId": 1,
    "monthlyPoints": {
      "JUNE": 0,
      "MAY": 450
    },
    "totalPoints": 450
  },
  {
    "customerId": 2,
    "monthlyPoints": {
      "MAY": 110,
      "MARCH": 260
    },
    "totalPoints": 370
  },
  {
    "customerId": 3,
    "monthlyPoints": {
      "APRIL": 49
    },
    "totalPoints": 49
  }
]
```

---

### Error Case (Customer Not Found)

```
http://localhost:8080/api/rewards/999
```

### Error Response

```json
{
  "timestamp": "2026-06-11T10:00:00.000000",
  "status": 404,
  "message": "Customer with id 999 not found"
}
```

---

## Project Structure

```
src/
├── main/
│   ├── java/com/rewards/
│   │   ├── controllers/
│   │   ├── dtos/
│   │   ├── entities/
│   │   ├── exceptions/
│   │   ├── repositories/
│   │   └── services/
│   │       ├── RewardsCalculator.java
│   │       └── serviceImpl/
│   │           └── RewardsServiceImpl.java
│   └── resources/
│       ├── application.yml
│       └── data.sql
└── test/
```

---

## Author
Vinay Kumar Pilla
Spring Boot Developer
