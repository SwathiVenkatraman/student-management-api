# Student Management REST API
### Built with Spring Boot + Java + MySQL

---

## Tech Stack
| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Database | MySQL 8 |
| ORM | Spring Data JPA (Hibernate) |
| Build Tool | Maven |
| Testing | Postman |

---

## Project Structure

```
student-management/
├── src/main/java/com/swathi/studentmanagement/
│   ├── StudentManagementApplication.java   ← Entry point
│   ├── controller/
│   │   └── StudentController.java          ← REST endpoints
│   ├── service/
│   │   └── StudentService.java             ← Business logic
│   ├── repository/
│   │   └── StudentRepository.java          ← Database queries
│   ├── model/
│   │   └── Student.java                    ← Entity/Table
│   └── exception/
│       ├── StudentNotFoundException.java
│       └── GlobalExceptionHandler.java
├── src/main/resources/
│   └── application.properties              ← DB config
└── pom.xml                                 ← Dependencies
```

---

## Setup Instructions

### Step 1: MySQL Setup
Open MySQL Workbench or terminal and run:
```sql
CREATE DATABASE student_db;
```
That's it — Spring Boot creates the `students` table automatically!

### Step 2: Update application.properties
Open `src/main/resources/application.properties` and update:
```properties
spring.datasource.password=your_actual_mysql_password
```

### Step 3: Run the Application
```bash
mvn spring-boot:run
```
Or run `StudentManagementApplication.java` from your IDE (IntelliJ/Eclipse).

Server starts at: **http://localhost:8080**

---

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/students | Get all students |
| GET | /api/students/{id} | Get student by ID |
| POST | /api/students | Create new student |
| PUT | /api/students/{id} | Update student |
| DELETE | /api/students/{id} | Delete student |

---

## Postman Testing Guide

### 1. Create a Student (POST)
- **URL:** `POST http://localhost:8080/api/students`
- **Body → raw → JSON:**
```json
{
  "name": "Swathi V",
  "email": "swathi@example.com",
  "department": "Computer Science",
  "cgpa": 8.27
}
```
- **Expected:** `201 Created`

### 2. Get All Students (GET)
- **URL:** `GET http://localhost:8080/api/students`
- **Expected:** `200 OK` with list of students

### 3. Get Student by ID (GET)
- **URL:** `GET http://localhost:8080/api/students/1`
- **Expected:** `200 OK` with student data

### 4. Update Student (PUT)
- **URL:** `PUT http://localhost:8080/api/students/1`
- **Body → raw → JSON:**
```json
{
  "name": "Swathi Venkatraman",
  "email": "swathi@example.com",
  "department": "EEE",
  "cgpa": 8.50
}
```
- **Expected:** `200 OK`

### 5. Delete Student (DELETE)
- **URL:** `DELETE http://localhost:8080/api/students/1`
- **Expected:** `200 OK` with success message

---

## Architecture (4-Layer)

```
HTTP Request
    ↓
Controller  (handles request/response)
    ↓
Service     (business logic)
    ↓
Repository  (database)
    ↓
MySQL DB
```

---

## Interview Talking Points

- Used **Spring Data JPA** instead of raw JDBC — reduces boilerplate code
- Followed **Constructor Injection** (better than @Autowired field injection)
- Added **@Valid + validation annotations** for input validation
- Implemented **Global Exception Handler** using @RestControllerAdvice
- Proper HTTP status codes: 200, 201, 400, 404, 500
- Clean **separation of concerns**: Controller → Service → Repository → DB
