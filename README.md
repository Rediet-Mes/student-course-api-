# 🎓 Student Course API

A complete **Spring Boot REST API** for managing students with full CRUD operations, validation, and exception handling.

---

## 📋 Table of Contents

- [Technologies Used](#technologies-used)
- [Features](#features)
- [Project Structure](#project-structure)
- [Setup Instructions](#setup-instructions)
- [API Endpoints](#api-endpoints)
- [Database Schema](#database-schema)
- [Error Handling](#error-handling)
- [Testing the API](#testing-the-api)
- [Future Improvements](#future-improvements)

---

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 21 | Programming language |
| **Spring Boot** | 4.1.0 | Framework |
| **Spring Data JPA** | - | Database ORM |
| **MySQL** | 8.0 | Database |
| **Maven** | - | Build tool |
| **Postman** | - | API testing |

---

## ✨ Features

### ✅ Completed Features

- [x] Create new student (`POST /api/students`)
- [x] Get all students (`GET /api/students`)
- [x] Get student by ID (`GET /api/students/{id}`)
- [x] Get student by email (`GET /api/students/email/{email}`)
- [x] Update student (`PUT /api/students/{id}`)
- [x] Delete student (`DELETE /api/students/{id}`)
- [x] Deactivate student (`PATCH /api/students/{id}/deactivate`)
- [x] Search students by name (`GET /api/students/search?name=`)
- [x] Get active students (`GET /api/students/active`)
- [x] Input validation (`@Valid`, `@NotBlank`, `@Email`)
- [x] Global exception handling (`@RestControllerAdvice`)
- [x] CORS configuration
- [x] Database connection (MySQL)
- [x] Layered architecture (Controller → Service → Repository)

### 🚀 Future Features

- [ ] Add `StudentResponseDTO`
- [ ] Add pagination and sorting
- [ ] Add Course entity with relationships
- [ ] Add JWT authentication
- [ ] Add unit tests
- [ ] Add Swagger documentation
- [ ] Add Docker support

---

## 📂 Project Structure

```
student-course-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── studentcourseapi/
│   │   │               ├── StudentCourseApiApplication.java
│   │   │               ├── config/
│   │   │               │   └── AppConfig.java
│   │   │               ├── controller/
│   │   │               │   └── StudentController.java
│   │   │               ├── dto/
│   │   │               │   └── StudentDTO.java
│   │   │               ├── entity/
│   │   │               │   └── Student.java
│   │   │               ├── exception/
│   │   │               │   ├── ResourceNotFoundException.java
│   │   │               │   ├── DuplicateResourceException.java
│   │   │               │   └── GlobalExceptionHandler.java
│   │   │               ├── repository/
│   │   │               │   └── StudentRepository.java
│   │   │               └── service/
│   │   │                   ├── StudentService.java
│   │   │                   └── StudentServiceImpl.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

---

## ⚙️ Setup Instructions

### Prerequisites

| Requirement | Version |
|-------------|---------|
| **JDK** | 21 or higher |
| **MySQL** | 8.0 or higher |
| **Maven** | 3.8 or higher |
| **IntelliJ IDEA** | Latest |

---

### Step 1: Clone the Repository

```bash
git clone https://github.com/Rediet-Mes/student-course-api.git
cd student-course-api
```

---

### Step 2: Create the Database

```sql
CREATE DATABASE IF NOT EXISTS student_course_db;
```

---

### Step 3: Configure `application.properties`

Update these lines with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_course_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password_here
```

---

### Step 4: Build and Run

```bash
# Using Maven
mvn clean install
mvn spring-boot:run

# OR using IntelliJ
# Click the green play button ▶️
```

---

### Step 5: Verify Application Started

**You should see:**

```
Started StudentCourseApiApplication in X.XXX seconds
Tomcat started on port 8080 (http) with context path '/'
```

---

## 📡 API Endpoints

### Student Endpoints

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| POST | `/api/students` | Create a new student | 201, 400, 409 |
| GET | `/api/students` | Get all students | 200 |
| GET | `/api/students/{id}` | Get student by ID | 200, 404 |
| GET | `/api/students/email/{email}` | Get student by email | 200, 404 |
| GET | `/api/students/active` | Get active students | 200 |
| GET | `/api/students/search?name=` | Search students by name | 200 |
| PUT | `/api/students/{id}` | Update student | 200, 400, 404, 409 |
| DELETE | `/api/students/{id}` | Delete student | 204, 404 |
| PATCH | `/api/students/{id}/deactivate` | Deactivate student | 204, 404 |

---

### Sample Request (POST)

```json
POST http://localhost:8080/api/students
Content-Type: application/json

{
    "firstName": "Alice",
    "lastName": "Johnson",
    "email": "alice@example.com",
    "dateOfBirth": "2000-01-15",
    "phoneNumber": "+1234567890"
}
```

### Sample Response (201 Created)

```json
{
    "id": 1,
    "firstName": "Alice",
    "lastName": "Johnson",
    "email": "alice@example.com",
    "dateOfBirth": "2000-01-15",
    "phoneNumber": "+1234567890",
    "enrollmentDate": "2026-08-08",
    "active": true
}
```

---

## 🗄️ Database Schema

### `students` Table

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier |
| `first_name` | VARCHAR(50) | NOT NULL | Student's first name |
| `last_name` | VARCHAR(50) | NOT NULL | Student's last name |
| `email` | VARCHAR(100) | NOT NULL, UNIQUE | Student's email |
| `date_of_birth` | DATE | - | Student's birth date |
| `phone_number` | VARCHAR(20) | - | Student's phone number |
| `enrollment_date` | DATE | - | Enrollment date |
| `is_active` | BOOLEAN | DEFAULT TRUE | Active status |

### ER Diagram

```
+------------------+
|     students     |
+------------------+
| id (PK)          |
| first_name       |
| last_name        |
| email (UNIQUE)   |
| date_of_birth    |
| phone_number     |
| enrollment_date  |
| is_active        |
+------------------+
```

---

## ❌ Error Handling

The API uses a global exception handler to return consistent error responses.

### Error Response Format

```json
{
    "timestamp": "2026-08-08T16:00:00",
    "message": "Student not found with ID: 1",
    "status": 404
}
```

### Validation Error Response

```json
{
    "timestamp": "2026-08-08T16:00:00",
    "errors": {
        "firstName": "First name is required",
        "email": "Invalid email format"
    },
    "status": 400
}
```

### HTTP Status Codes

| Code | Description |
|------|-------------|
| 200 | OK - Request successful |
| 201 | Created - Student created |
| 204 | No Content - Student deleted |
| 400 | Bad Request - Validation failed |
| 404 | Not Found - Student not found |
| 409 | Conflict - Duplicate email |

---

## 🧪 Testing the API

### Using Postman

1. **Import the collection** (coming soon)
2. **Set Base URL**: `http://localhost:8080`
3. **Test each endpoint**

### Sample Test Data

```json
{
    "firstName": "Alice",
    "lastName": "Johnson",
    "email": "alice@example.com",
    "dateOfBirth": "2000-01-15",
    "phoneNumber": "+1234567890"
}
```

---

## 🔒 JPA Annotations Used

| Annotation | Purpose |
|------------|---------|
| `@Entity` | Marks class as a JPA entity |
| `@Table(name = "students")` | Maps to database table |
| `@Id` | Marks primary key |
| `@GeneratedValue` | Auto-generates ID |
| `@Column` | Maps field to column |
| `@NotBlank` | Validates non-empty string |
| `@Email` | Validates email format |
| `@Past` | Validates past date |
| `@Size` | Validates length |
| `@Pattern` | Validates regex pattern |

---

## 🚀 Future Improvements

- [ ] Add pagination and sorting
- [ ] Add Course entity with relationships
- [ ] Add JWT authentication
- [ ] Add unit tests with JUnit
- [ ] Add integration tests
- [ ] Add Swagger/OpenAPI documentation
- [ ] Add Docker containerization
- [ ] Add CI/CD pipeline
- [ ] Add logging with SLF4J

---

## 📊 Developer Roadmap Status

### Phase 1 Completed ✅

| Day | Topic | Status |
|-----|-------|--------|
| Day 1 | Project Setup & Architecture | ✅ 95% |
| Day 2 | JPA Entity & Database Modeling | ✅ 71% |
| Day 3 | Service Layer & Business Logic | ✅ 91% |
| Day 4 | REST Controllers & CRUD APIs | ✅ 100% |
| Day 5 | DTO, Validation & Exception Handling | ✅ 77% |

---

## 👨‍💻 Author

**Rediet Mesfin**

- GitHub: [@Rediet-Mes](https://github.com/Rediet-Mes)

---

## 📄 License

This project is for educational purposes.

---

## 🙏 Acknowledgments

- Spring Boot documentation
- Baeldung tutorials
- Java community

---

## ⭐ Support

If you found this useful, give it a ⭐ on GitHub!