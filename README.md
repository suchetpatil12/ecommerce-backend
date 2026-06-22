# E-Commerce Backend with Database Integration

A RESTful backend application built using **Java, Spring Boot, PostgreSQL, Spring Data JPA, and Flyway**. The application provides APIs to manage products, categories, users, orders, and payments while demonstrating database integration, layered architecture, and database version control.

---

## Tech Stack

- Java 23
- Spring Boot
- Spring Data JPA (Hibernate)
- PostgreSQL
- Flyway Migration
- Maven
- Lombok
- REST APIs
- Postman

---

## Features

- Product Management
- Category Management
- User Management
- Order Management
- Payment Management
- PostgreSQL Database Integration
- Flyway Database Versioning
- CRUD Operations
- Layered Architecture (Controller → Service → Repository → Database)

---

## Project Structure

```
src
 ├── main
 │   ├── java
 │   │   └── week7_ecommerce_backend
 │   │        ├── config
 │   │        ├── controller
 │   │        ├── dto
 │   │        ├── entity
 │   │        ├── enums
 │   │        ├── exception
 │   │        ├── repository
 │   │        ├── service
 │   │        └── util
 │   │
 │   └── resources
 │        ├── db
 │        │    └── migration
 │        │         ├── V1__initial_schema.sql
 │        │         ├── V2__seed_data.sql
 │        │         └── V3__add_indexes.sql
 │        └── application.properties
```

---

## Database

Database: **PostgreSQL**

Tables:

- Categories
- Products
- Users
- Orders
- Order Items
- Payments
- Flyway Schema History

---

## Flyway Migrations

The project uses Flyway for database version control.

Migration Files:

- V1__initial_schema.sql
- V2__seed_data.sql
- V3__add_indexes.sql

On application startup, Flyway automatically:

- Creates database schema
- Inserts initial data
- Creates indexes
- Tracks migration history

---

## API Endpoints

### Category APIs

| Method | Endpoint |
|---------|-----------|
| GET | /api/categories |
| GET | /api/categories/{id} |
| POST | /api/categories |
| PUT | /api/categories/{id} |
| DELETE | /api/categories/{id} |

---

### Product APIs

| Method | Endpoint |
|---------|-----------|
| GET | /api/products |
| GET | /api/products/{id} |
| POST | /api/products |
| PUT | /api/products/{id} |
| DELETE | /api/products/{id} |

---

### User APIs

| Method | Endpoint |
|---------|-----------|
| GET | /api/users |
| GET | /api/users/{id} |
| POST | /api/users |
| PUT | /api/users/{id} |
| DELETE | /api/users/{id} |

---

### Order APIs

| Method | Endpoint |
|---------|-----------|
| GET | /api/orders |
| GET | /api/orders/{id} |
| POST | /api/orders |
| PUT | /api/orders/{id} |
| DELETE | /api/orders/{id} |

---

### Payment APIs

| Method | Endpoint |
|---------|-----------|
| GET | /api/payments |
| GET | /api/payments/{id} |
| POST | /api/payments |
| PUT | /api/payments/{id} |
| DELETE | /api/payments/{id} |

---

## How to Run

### Clone Repository

```bash
git clone <repository-url>
```

### Navigate

```bash
cd week7-ecommerce-backend
```

### Configure PostgreSQL

Update `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/ecommerce_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### Run

```bash
mvn spring-boot:run
```

or run

```
Week7EcommerceBackendApplication.java
```

---

## Testing

The APIs were tested using **Postman**.

Example:

```
GET http://localhost:8080/api/products
```

```
GET http://localhost:8080/api/categories
```

---

## Learning Outcomes

- Spring Boot REST API Development
- PostgreSQL Integration
- Spring Data JPA
- Hibernate ORM
- Flyway Database Migration
- Layered Architecture
- CRUD Operations
- Database Relationships
- REST API Testing using Postman

---

## Future Enhancements

- Spring Security
- JWT Authentication
- Role-Based Authorization
- DTO Mapping
- Validation
- Global Exception Handling
- Swagger/OpenAPI Documentation
- Docker Containerization
- Unit Testing
- Pagination and Sorting

---

## Author

**Suchet Patil**

MCA Graduate | Java Full Stack Developer
