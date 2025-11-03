# MELI Orders System

This project is a Spring Boot 3.0 application designed to manage orders for an online store, as part of the "Spring and Spring Boot in Java for Web Applications" challenge. It implements a REST API for CRUD operations on orders, connected to a PostgreSQL database, with comprehensive API documentation via Swagger/OpenAPI and full test coverage.

---

## 🧰 Prerequisites
- **Java**: 17 or higher
- **Maven**: 3.8.0 or higher
- **PostgreSQL**: 13 or higher
- **Git**: For cloning the repository
- **Postman**: For testing the API (optional, Swagger UI available)

---

## ⚙️ Setup and Execution

### 1. Clone the Repository
```bash
git clone https://github.com/anacasx/5_MELI.git
cd 5_MELI
```

### 2. Install and Configure PostgreSQL

Ensure PostgreSQL is installed on your system:
```bash
sudo apt update
sudo apt install postgresql postgresql-contrib
```

Start PostgreSQL and enable it to run on boot:
```bash
sudo systemctl start postgresql
sudo systemctl enable postgresql
```

Create the databases and user:
```bash
sudo -u postgres psql
```

In the PostgreSQL prompt, run:
```sql
CREATE DATABASE ordersdb;
CREATE DATABASE ordersdb_test;
CREATE USER meli_user WITH PASSWORD 'meli2025';
GRANT ALL PRIVILEGES ON DATABASE ordersdb TO meli_user;
GRANT ALL PRIVILEGES ON DATABASE ordersdb_test TO meli_user;
\q
```

### 3. Configure Application Profiles

The application uses Spring profiles for different environments:

#### Development Profile (default)
- **File**: `src/main/resources/application.yml`
- **Port**: 8080
- **Database**: `ordersdb`
- **DDL**: `update` (preserves data)

#### Test Profile
- **File**: `src/main/resources/application-test.yml`
- **Port**: 8081
- **Database**: `ordersdb_test`
- **DDL**: `create-drop` (clean database for each test)
- **Swagger UI**: Disabled

#### Production Profile
- **File**: `src/main/resources/application-prod.yml`
- **Port**: 8082
- **Database**: Production database
- **DDL**: `validate` (no schema changes)

### 4. Build the Project

```bash
mvn clean install
```

### 5. Run the Application

**Using the startup script (Linux/Mac):**
```bash
./start.sh
```

**Using Maven (any OS):**
```bash
# Development profile (default)
mvn spring-boot:run

# Test profile
mvn spring-boot:run -Dspring-boot.run.profiles=test

# Production profile
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

**Using environment variable:**
```bash
export SPRING_PROFILES_ACTIVE=dev
java -jar target/meli-0.0.1-SNAPSHOT.jar
```

The application will start on:
- Development: http://localhost:8080
- Test: http://localhost:8081
- Production: http://localhost:8082

---

## 📚 API Documentation (Swagger/OpenAPI)

### Access Swagger UI

Once the application is running, access the interactive API documentation:

- **Development**: http://localhost:8080/swagger-ui.html
- **Test**: http://localhost:8081/swagger-ui.html (if enabled)
- **Production**: http://localhost:8082/swagger-ui.html

### OpenAPI Specification

The OpenAPI specification in JSON format is available at:
- http://localhost:8080/api-docs

### Features

-  Interactive API testing directly from the browser
-  Complete endpoint documentation with examples
-  Request/response schemas
-  Try-it-out functionality for all endpoints
-  Multiple server configurations (dev, test, prod)

---

## 🔍 Testing the API

### Option 1: Swagger UI (Recommended)

Use the Swagger UI interface at http://localhost:8080/swagger-ui.html for interactive testing.

### Option 2: Postman Collection

Import the Postman collection (`MELI_Orders_API.postman_collection.json`) into Postman to test the API.

### API Endpoints

| Method     | Endpoint           | Description              | Request Body |
| :--------- | :----------------- | :----------------------- | :----------- |
| **POST**   | `/api/orders`      | Create a new order       | Order JSON   |
| **GET**    | `/api/orders/{id}` | Retrieve an order by ID  | -            |
| **GET**    | `/api/orders`      | List all orders          | -            |
| **PUT**    | `/api/orders/{id}` | Update an existing order | Order JSON   |
| **DELETE** | `/api/orders/{id}` | Delete an order by ID    | -            |

### Example Request Body

```json
{
  "customerId": "CUST-12345",
  "productDetails": "Laptop, Mouse, Keyboard",
  "total": 1299.99,
  "orderDate": "2025-11-03T10:15:30"
}
```

---

## 🧪 Running Tests

### Execute All Tests

```bash
mvn test
```

### Execute Specific Test Types

**Unit tests only:**
```bash
mvn test -Dtest=*Test
```

**Integration tests only:**
```bash
mvn test -Dtest=*IntegrationTest
```

### Test Coverage Report

Generate a test coverage report with JaCoCo:
```bash
mvn clean test jacoco:report
```

View the report at: `target/site/jacoco/index.html`

### Test Structure

#### Unit Tests (`OrderServiceTest.java`)
- Tests business logic in isolation using mocks
- No database interaction
- Fast execution
- Coverage: Service layer methods

#### Integration Tests (`OrderControllerIntegrationTest.java`)
- Tests complete request-response flow
- Database interaction included
- Tests HTTP endpoints with real Spring context
- Coverage: Controller → Service → Repository → Database

### Test Scenarios Covered

 Create order successfully  
 Retrieve existing order by ID  
 Retrieve non-existent order (404)  
 List all orders  
 Update existing order  
 Update non-existent order (404)  
 Delete order successfully  
 Edge cases and error scenarios

### Testing Best Practices

- All tests use the `test` profile with isolated PostgreSQL database
- Tests are transactional and roll back after execution
- No test data pollution between test runs
- Tests cover success cases, edge cases, and failure scenarios
- Test database uses `create-drop` to ensure clean state

---

## 🧩 Project Structure

```
5_MELI/
├── src/
│   ├── main/
│   │   ├── java/com/meli/orders/
│   │   │   ├── config/
│   │   │   │   └── OpenApiConfig.java          # Swagger configuration
│   │   │   ├── controller/
│   │   │   │   └── OrderController.java        # REST endpoints
│   │   │   ├── entity/
│   │   │   │   └── Order.java                  # JPA entity
│   │   │   ├── repository/
│   │   │   │   └── OrderRepository.java        # Data access layer
│   │   │   ├── service/
│   │   │   │   └── OrderService.java           # Business logic
│   │   │   └── Application.java                # Main application class
│   │   └── resources/
│   │       ├── application.yml                 # Default configuration
│   │       ├── application-dev.yml             # Development profile
│   │       ├── application-test.yml            # Test profile
│   │       └── application-prod.yml            # Production profile
│   └── test/
│       └── java/com/meli/orders/
│           ├── controller/
│           │   └── OrderControllerIntegrationTest.java  # Integration tests
│           └── service/
│               └── OrderServiceTest.java                # Unit tests
├── MELI_Orders_API.postman_collection.json    # Postman collection
├── start.sh                                    # Startup script
├── README.md                                   # This file
├── DECISIONS.md                                # Technical decisions log
└── pom.xml                                     # Maven configuration
```

---

## 📖 Code Documentation

### Documentation Standards

- **JavaDoc**: All public classes, methods, and fields are documented
- **Naming Conventions**: Follows standard Java naming conventions
- **Clean Code**: Readable, maintainable, and well-structured code
- **MVC Pattern**: Clear separation of concerns (Controller → Service → Repository)

### Key Documentation Features

- Comprehensive class-level documentation
- Method parameter descriptions
- Return value documentation
- Exception documentation where applicable
- Swagger/OpenAPI annotations for API documentation

---

## 🔐 Environment Configuration

### System Variables

You can override configuration using environment variables:

```bash
# Database configuration
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/ordersdb
export SPRING_DATASOURCE_USERNAME=meli_user
export SPRING_DATASOURCE_PASSWORD=meli2025

# Server port
export SERVER_PORT=8080

# Active profile
export SPRING_PROFILES_ACTIVE=dev
```

### Profile-Specific Configuration

Each profile has specific settings optimized for its environment:

| Setting          | Development | Test        | Production |
| :--------------- | :---------- | :---------- | :--------- |
| **Port**         | 8080        | 8081        | 8082       |
| **DDL Auto**     | update      | create-drop | validate   |
| **Show SQL**     | true        | true        | false      |
| **Swagger UI**   | enabled     | disabled    | enabled    |

---

## 🛠️ Technologies Used

- **Framework**: Spring Boot 3.5.6
- **Language**: Java 17
- **Build Tool**: Maven
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA / Hibernate
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Testing**: JUnit 5, Mockito, Spring Test
- **Version Control**: Git

---

## 📝 Additional Resources

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI Spec**: http://localhost:8080/api-docs
- **GitHub Repository**: https://github.com/anacasx/5_MELI
- **Technical Decisions**: See `DECISIONS.md`

---

## 👤 Author

**Xóchitl Analí Cabañas Mota**  
Digital NAO - Spring and Spring Boot Challenge  
Date: November 2025

---

## 📄 License

This project is part of the Digital NAO learning experience and is intended for educational purposes.