# Loyalty Points API

## Overview
This project is a Spring Boot RESTful API for managing customer loyalty points.  
It follows event sourcing principles: all point transactions are stored as immutable events, and balances are always calculated by replaying the event history.

---

## Questions I Would Ask in a Real Project
- Should points ever expire after a certain period?
- Can customers change account levels (e.g., Bronze → Silver)? If yes, how is that tracked?
- Are partial redemptions allowed (e.g., redeeming points in chunks)?
- Should purchases be recorded in currencies other than USD, and how do we handle exchange rates?
- Do we need to support concurrent updates (e.g., multiple purchases at the same time)?
- Should the API expose admin endpoints for managing customers (create/update/delete)?
- How should we handle rounding rules if bonus points are fractional? (Currently rounded down).
- Is there a need for audit logging beyond the event store?

---

## Assumptions Made
- All requests are authenticated; authorization is mocked and not implemented.
- Points never expire.
- Customers are created manually in the database (no API for customer creation in this version).
- Account levels are fixed once assigned.
- Purchases are assumed to be in USD.
- Bonus points are always rounded down to whole numbers.
- The system is single‑tenant and does not handle multi‑tenant scenarios.

---

## Known Limitations / Shortcuts
- No real security (authentication/authorization) is implemented.
- No concurrency handling (e.g., optimistic locking).
- No validation for purchase amounts (negative or zero values).
- No customer management endpoints (create/update/delete).
- Error handling is minimal (basic 404 and 400 responses).
- The event store is an H2 in‑memory database, so data is lost when the app restarts.
- Test coverage focuses on business logic and API basics, not exhaustive edge cases.

---

## API Endpoints
GET    /api/customers/{id}               → Get customer details + current balance
POST   /api/customers/{id}/purchases     → Record purchase, calculate points
POST   /api/customers/{id}/redemptions   → Redeem points
GET    /api/customers/{id}/transactions  → Get transaction history

---


## Final Notes
This implementation demonstrates:
- Clean separation of concerns (controller, service, repository, model).
- Event sourcing applied to loyalty points.
- RESTful API design with proper status codes.
- Basic but meaningful test coverage.

In a real production system, I would extend this with proper security, persistence in a relational DB, customer management endpoints, and more robust error handling.


---

## Below I am adding curl command for all the api and Postman screenshots. 
1. GET Customer Details
   -curl -X GET "http://localhost:8080/api/customers/cust-123"
![img.png](img.png)
2. Record a purchase
   -curl -X POST "http://localhost:8080/api/customers/cust-123/purchases?amount=100.0"
![img_1.png](img_1.png)
3. Reedem points
   -curl -X POST "http://localhost:8080/api/customers/cust-123/redemptions?points=50"
![img_2.png](img_2.png)
4. Get customer transactions
   -curl -X GET "http://localhost:8080/api/customers/cust-123/transactions"
![img_3.png](img_3.png)


Anyone who try to test it just need to start the application and use these curl
H2 database records are entered in data.sql file so it automatically pulls them.