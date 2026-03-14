# Course API - Spring Boot REST Application

A simple yet comprehensive REST API for managing university courses built with Spring Boot, following best practices of controller, service, and model layer architecture.

## Project Structure

```
courseapi/
├── src/
│   ├── main/
│   │   ├── java/com/university/courseapi/
│   │   │   ├── model/
│   │   │   │   └── Course.java
│   │   │   ├── service/
│   │   │   │   └── CourseService.java
│   │   │   ├── controller/
│   │   │   │   └── CourseController.java
│   │   │   └── CourseapiApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/university/courseapi/
├── pom.xml
└── README.md
```

## Technologies & Dependencies

- **Spring Boot 3.2.3**
- **Java 17**
- **Maven** (Build Tool)
- **Spring Web** (REST API)
- **Spring Data JPA** (Database Layer)
- **H2 Database** (In-Memory Database)
- **Lombok** (Code Generation - Optional)

## Project Setup

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- VS Code or any IDE

### Installation

1. Open the project in VS Code
2. Ensure Java 17 is installed: `java -version`
3. Build the project:
   ```bash
   mvn clean install
   ```

## Running the Application

```bash
mvn spring-boot:run
```

The server will start at **http://localhost:8080**

## API Endpoints

### 1. Create Course
- **POST** `/courses`
- **Body:**
  ```json
  {
    "courseId": 1,
    "title": "Java Programming",
    "duration": "3 Months",
    "fee": 5000
  }
  ```
- **Response:** `201 CREATED`

### 2. Get All Courses
- **GET** `/courses`
- **Response:** `200 OK` with list of all courses

### 3. Get Course by ID
- **GET** `/courses/{id}`
- **Response:** `200 OK` if found, `404 NOT_FOUND` if not found

### 4. Update Course
- **PUT** `/courses/{id}`
- **Body:**
  ```json
  {
    "title": "Advanced Java",
    "duration": "4 Months",
    "fee": 6000
  }
  ```
- **Response:** `200 OK` if successful, `404 NOT_FOUND` if not found

### 5. Delete Course
- **DELETE** `/courses/{id}`
- **Response:** `200 OK` if deleted, `404 NOT_FOUND` if not found

### 6. Search Courses by Title
- **GET** `/courses/search/{title}`
- **Response:** `200 OK` with matching courses

## HTTP Status Codes

| Operation | Status Code |
|-----------|------------|
| Success | 200 OK |
| Created | 201 CREATED |
| Bad Request | 400 BAD_REQUEST |
| Not Found | 404 NOT_FOUND |

## Testing with Postman

1. Import the API endpoints in Postman
2. Set the base URL to `http://localhost:8080`
3. Test all CRUD operations

### Sample Course Data

```json
{
  "courseId": 1,
  "title": "Java Programming",
  "duration": "3 Months",
  "fee": 5000
}
```

## Architecture

### Model Layer (Course.java)
- Represents the Course entity with properties: `courseId`, `title`, `duration`, `fee`
- Includes constructors, getters, and setters

### Service Layer (CourseService.java)
- Contains business logic
- Methods for CRUD operations and search functionality
- Uses ArrayList for in-memory data storage

### Controller Layer (CourseController.java)
- REST endpoints mapped to HTTP methods
- Handles HTTP requests and responses
- Returns appropriate HTTP status codes
- Input validation for course title

## Features

✅ CRUD Operations (Create, Read, Update, Delete)  
✅ Search by Course Title  
✅ Input Validation  
✅ HTTP Status Codes  
✅ RESTful API Design  
✅ In-Memory Data Storage  
✅ Spring Dependency Injection  

## Database

- **H2 Database** (In-Memory)
- Console accessible at: `http://localhost:8080/h2-console`
- Username: `sa`
- Password: (empty)

## Future Enhancements

1. Replace ArrayList with JPA/Database persistence
2. Add Spring Data JPA repositories
3. Implement global exception handling with `@ControllerAdvice`
4. Add comprehensive unit and integration tests
5. Add Swagger/OpenAPI documentation
6. Implement pagination and filtering
7. Add authentication and authorization
8. Database migration with Flyway

## Notes

- This is an in-memory implementation suitable for learning and lab submissions
- For production use, integrate with a persistent database (MySQL, PostgreSQL)
- Consider adding comprehensive error handling and logging
- Add unit tests for service and controller layers

## Author

Created as a learning exercise for university course management system.
