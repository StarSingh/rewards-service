# Rewards Service

Spring Boot REST API that calculates customer reward points.

## Problem Statement
Customers earn:
- 2 points for every dollar spent over $100
- 1 point for every dollar spent between $50 and $100

## API Endpoint
**POST** http://localhost:8080/api/rewards


## Features
- Dynamic month calculation
- Multiple customers
- Unit tests
- Exception handling

## Tech Stack
- Java 17
- Spring Boot
- JUnit 5
- 
## Sample Request
```json
[
  {
    "customerId": "C1",
    "amount": 120,
    "transactionDate": "2024-01-10"
  },
  {
    "customerId": "C1",
    "amount": 90,
    "transactionDate": "2024-02-15"
  }
]

## Sample Response
```json

[
  {
    "customerId": "C1",
    "monthlyPoints": {
      "2024-01": 90,
      "2024-02": 40
    },
    "totalPoints": 130
  }
]
