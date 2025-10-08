# Contact Form API

A RESTful API built with Spring Boot for managing contact form submissions.

## Features

- ✅ Full CRUD Operations (Create, Read, Update, Delete)
- ✅ MySQL Database Integration
- ✅ Input Validation
- ✅ Swagger/OpenAPI Documentation
- ✅ Exception Handling
- ✅ Duplicate Email Prevention
- ✅ CORS Enabled

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

## Setup Instructions

### 1. Create MySQL Database

```sql
CREATE DATABASE contact_form_db;
```

### 2. Configure Database

Update `src/main/resources/application.properties`:

```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Build and Run

```bash
mvn clean install
mvn spring-boot:run
```

### 4. Access Swagger UI

Open browser: http://localhost:8080/swagger-ui.html

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/contacts` | Create new contact |
| GET | `/api/contacts` | Get all contacts |
| GET | `/api/contacts/{id}` | Get contact by ID |
| PUT | `/api/contacts/{id}` | Update contact |
| DELETE | `/api/contacts/{id}` | Delete contact |

## Sample Request

```json
{
  "name": "John Doe",
  "mobileNumber": "9876543210",
  "email": "john@example.com",
  "companyName": "Acme Corp",
  "message": "Interested in your products"
}
```

## License

Apache 2.0
