# Expense Tracker

A Spring Boot application for managing personal expenses with user authentication and RESTful APIs.

## Current Features

- **User Registration:** Register new users via `/api/users/register`.
- **Authentication:** HTTP Basic authentication for protected endpoints.
- **Expense Management:**
  - Add, view, update, and delete expenses.
  - Only authenticated users can manage their expenses.
- **Role Management:** Users have roles for authorization.
- **Exception Handling:** Custom error responses for invalid requests.
- **H2 Database:** In-memory database for development and testing.
- **Spring Security:** Secure endpoints and allow public access to registration.
- **Unit & Integration Tests:** Ensures reliability of core features.

## Coming Soon

- **Token-Based Authentication (JWT):**
  - Secure endpoints using JWT tokens instead of HTTP Basic Auth.
  - Login endpoint to issue JWT tokens.
  - Middleware to validate JWT on each request.
- **Swagger/OpenAPI Documentation:**
  - Interactive API docs for easier testing and integration.
- **User Profile Management:**
  - Update user details and change password.
- **Expense Categories & Analytics:**
  - Categorize expenses and view spending analytics.
- **Production Database Support:**
  - Switch from H2 to a persistent database (e.g., PostgreSQL).

## How to Run

1. Clone the repository.
2. Build with Maven: `mvn clean install`
3. Run: `mvn spring-boot:run`
4. Access H2 console at `/h2-console` (default port: 9090).

## API Endpoints

- `POST /api/users/register` — Register a new user
- `GET/POST/PUT/DELETE /api/expenses` — Manage expenses (requires authentication)

## Contact

For questions or contributions, open an issue or submit a pull request.
