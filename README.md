# Rewards Service

Spring Boot REST API that calculates customer reward points.

## Problem Statement
Customers earn:
- 2 points for every dollar spent over $100
- 1 point for every dollar spent between $50 and $100

## Design Approach
REST-based Spring Boot application
Clean layered architecture:
Controller
Service
Repository
No database used (as per requirement)
Transactions are loaded from an in-memory repository
Easily extendable to DB/JPA in future


## API Endpoint
- Get Rewards by Customer ID
**GET** http://localhost:8080/api/rewards/{customerId}
-Get Rewards for All Customers
**GET**  http://localhost:8080/api/rewards/{customerId}


## Features
- Dynamic month calculation
- Multiple customers
- Unit tests
- Exception handling

## Tech Stack
-Java 17
-Spring Boot
-Spring Web
-JUnit 5
-Mockito
-Maven

## Project Structure
src/main/java
com.example.rewards
- controller
    - RewardsController.java
- service
    - RewardsService.java
    - RewardsServiceImpl.java
- repository
    - TransactionRepository.java
- model
    - Transaction.java
    - RewardsResponse.java
- RewardsServiceApplication.java



## Sample Transaction Data
```json
{
  "customerId": "C1",
  "amount": 120,
  "transactionDate": "2024-01-10"
}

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

