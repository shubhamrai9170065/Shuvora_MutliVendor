# ShuVora – Multi-Vendor E-Commerce Backend

ShuVora is a Spring Boot REST API for a multi-vendor e-commerce platform. It provides backend functionality for customers, sellers, and administrators, including product/catalog management, shopping carts, orders, payments, and storefront content.

> **Project status:** This repository is under active development. Review the configuration and payment integration notes below before running it or deploying it.

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot 4.2.0
- **Build tool:** Gradle
- **Database:** PostgreSQL
- **Persistence:** Spring Data JPA / Hibernate
- **Security:** Spring Security, JWT, BCrypt
- **API documentation:** Springdoc OpenAPI / Swagger UI
- **Email:** Spring Boot Mail (SMTP)
- **HTTP client:** Spring WebClient
- **Payments:** Razorpay integration and Stripe SDK dependency
- **Monitoring:** Spring Boot Actuator
- **Utilities:** Lombok

## Features

### Customer
- User registration and authentication
- OTP-based email verification flows
- JWT-based authentication
- Product browsing and filtering
- Product reviews
- Shopping cart and wishlist management
- Order creation and order tracking
- Payment order handling

### Seller
- Seller registration and authentication
- Seller profile and business details
- Product creation and management
- Seller order management
- Seller report functionality

### Admin
- Admin endpoints and dashboard/reporting functionality
- Coupon management
- Storefront/home-page category management

### Payments and notifications
- Razorpay payment-link creation and payment verification
- Stripe Checkout session creation code is present; configure and verify the Stripe secret key before using this flow
- SMTP email integration for application emails

## Project Structure

The main application package is `com.shuvora`.

```text
src/
└── main/
    ├── java/com/shuvora/
    │   ├── config/       # Security, JWT and WebClient configuration
    │   ├── controller/   # REST API controllers
    │   ├── domain/       # Enums and domain constants
    │   ├── entity/       # JPA entities
    │   ├── exceptions/   # Custom exceptions and exception handling
    │   ├── mapper/       # Entity/request/response mapping
    │   ├── repository/   # Spring Data repositories
    │   ├── request/      # API request DTOs
    │   ├── response/     # API response DTOs
    │   ├── service/      # Service interfaces
    │   │   └── impl/     # Service implementations
    │   └── utils/        # Utility classes
    └── resources/
        └── application.yaml
```

## Prerequisites

Install the following before running the project:

- JDK 21
- PostgreSQL database
- Git
- An IDE such as IntelliJ IDEA (recommended)

You will also need SMTP credentials for email functionality and Razorpay credentials for Razorpay payment functionality.

## Configuration

The application runs on port **9090** and imports an optional `.env` file from the project root.

1. Create a local `.env` file in the project root.
2. Add the configuration values required by your environment.
3. Never commit real credentials or API keys.

Example `.env` template:

```properties
DB_URL=jdbc:postgresql://localhost:5432/shuvora
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password

MAIL_USERNAME=your_email_address
MAIL_PASSWORD=your_email_app_password

RAZORPAY_KEY_ID=your_razorpay_key_id
RAZORPAY_KEY_SECRET=your_razorpay_key_secret

# Add this when the Stripe integration is refactored to read its key from configuration.
STRIPE_SECRET_KEY=your_stripe_secret_key
```

Use your actual PostgreSQL connection URL and provider-issued credentials. Do not use the example values as real credentials.

## Run Locally

Clone the repository:

```bash
git clone https://github.com/shubhamrai9170065/Shuvora_MutliVendor.git
cd Shuvora_MutliVendor
```

Create and configure the root `.env` file, then run the application.

**Windows (PowerShell):**

```powershell
.\gradlew.bat bootRun
```

**macOS / Linux:**

```bash
./gradlew bootRun
```

The API base URL is:

```text
http://localhost:9090
```

To build the project:

```bash
./gradlew clean build
```

On Windows, use `gradlew.bat clean build`.

## API Documentation and Monitoring

With the application running:

- **Swagger UI:** http://localhost:9090/swagger-ui/index.html
- **OpenAPI JSON:** http://localhost:9090/v3/api-docs
- **Actuator health:** http://localhost:9090/actuator/health

Swagger and Actuator endpoints are subject to the application's security and endpoint-exposure configuration.

## Database Notes

The current JPA configuration uses Hibernate `ddl-auto: update` and SQL logging. This is convenient during local development, but it should not be treated as a production database migration strategy. For production, use reviewed schema migrations (for example, Flyway or Liquibase), disable verbose SQL logging, and back up the database before schema changes.

## Payment Integration Notes

- Razorpay credentials are read from `razorpay.key.id` and `razorpay.key.secret`, which are populated from environment variables.
- The Stripe Checkout implementation currently needs its secret key moved into external configuration. Do not put payment secrets directly in Java source code.
- Configure valid success/cancel callback URLs for the frontend and verify payment status on the backend. Do not rely only on a browser redirect to mark an order as paid.
- Use provider test-mode credentials while developing.

## Security Checklist

Before making this repository or a deployment available:

- Keep `.env` out of Git and ensure it is listed in `.gitignore`.
- If credentials have ever been committed or exposed, revoke/rotate them with their providers. Removing the file in a later commit does not remove its values from Git history.
- Move all secrets, including Stripe credentials and JWT signing keys, into environment variables or a secret manager.
- Restrict CORS to the frontend origins that actually need access.
- Review authorization rules for customer, seller, and admin endpoints.
- Avoid exposing sensitive Actuator endpoints publicly.
- Use HTTPS and production-grade database credentials in deployed environments.

## Testing

Run the automated test suite with:

```bash
./gradlew test
```

The repository currently contains a Spring Boot application context test. Add unit and integration tests for authentication, authorization, product operations, cart/order workflows, and payment verification as those modules evolve.

## Contributing

1. Fork the repository.
2. Create a feature branch.
3. Make and test your changes.
4. Open a pull request with a clear description of the changes.

## Author

**ShuVora – Multi-Vendor E-Commerce Backend**

Repository: https://github.com/shubhamrai9170065/Shuvora_MutliVendor
