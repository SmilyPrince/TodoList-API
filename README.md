# Todo List REST API with Exception Handling

A robust and comprehensive Todo management REST API built with **Spring Boot 3**, **MySQL**, and **JPA/Hibernate**. This application provides full CRUD operations for managing todo items with **custom exception handling**, proper error responses, and database integration.

## 🚀 Features

- **Complete CRUD Operations** (Create, Read, Update, Delete)
- **RESTful API design** with proper HTTP status codes
- **Custom Exception Handling** with `@ControllerAdvice`
- **MySQL database integration** with JPA/Hibernate
- **Automatic table creation** and schema management
- **Status-based filtering** (PENDING, IN_PROGRESS, COMPLETED)
- **Date-based queries** for due dates
- **Global error handling** with meaningful error messages
- **Proper HTTP response codes** for different scenarios

## 🛠 Technologies Used

- **Backend Framework:** Spring Boot 3.5.4
- **Database:** MySQL 8.0+
- **ORM:** JPA/Hibernate 6.6.22
- **Build Tool:** Maven
- **Java Version:** 21
- **Connection Pool:** HikariCP
- **Exception Handling:** Custom exceptions with @ControllerAdvice
- **API Testing:** Postman compatible

## 📋 Prerequisites

Before running this application, make sure you have:

- **Java 21** or higher installed
- **MySQL 8.0+** running on your system
- **Maven 3.6+** for building the project
- **Git** for version control
- **Postman** or similar tool for API testing (optional)

## 🔧 Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/todolist-api.git
cd todolist-api
```

### 2. Database Configuration
Create a MySQL database:
```sql
CREATE DATABASE todolist_db;
```

### 3. Update Configuration
Edit `src/main/resources/application.properties`:
```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/todolist_db?createDatabaseIfNotExist=true
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Server Configuration
server.port=8080
```

### 4. Build and Run
```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Endpoints

| Method | Endpoint      | Description     | Request Body    | Success Response | Error Response     |
|--------|---------------|-----------------|-----------------|------------------|--------------------|
| GET    | `/todos`      | Get all todos   | None            | 200 OK           | 500 Internal Error |
| GET    | `/todos/{id}` | Get todo by ID  | None            | 200 OK           | 400 Bad Request    |
| POST   | `/todos`      | Create new todo | Todo JSON       | 201 Created      | 400 Bad Request    |
| PUT    | `/todos/{id}` | Update todo     | TodoEntity JSON | 200 OK           | 400 Bad Request    |
| DELETE | `/todos/{id}` | Delete todo     | None            | 200 OK           | 400 Bad Request    |

### Request/Response Examples

#### Create Todo (POST /api/todos)
**Request Body:**
```json
{
  "title": "Complete Spring Boot Project",
  "description": "Finish the Todo API with exception handling",
  "status": "PENDING",
  "dueDate": "2025-08-20",
  "createdAt": "2025-08-15T13:30:00"
}
```

**Success Response (201 Created):**
```json
"Task created successfully"
```

#### Get All Todos (GET /api/todos)
**Success Response (200 OK):**
```json
[
  {
    "id": 1,
    "title": "Complete Spring Boot Project",
    "description": "Finish the Todo API with exception handling",
    "status": "PENDING",
    "dueDate": "2025-08-20",
    "createdAt": "2025-08-15T13:30:00"
  }
]
```

#### Get Todo by ID (GET /api/todos/1)
**Success Response (200 OK):**
```json
{
  "id": 1,
  "title": "Complete Spring Boot Project",
  "description": "Finish the Todo API with exception handling",
  "status": "PENDING",
  "dueDate": "2025-08-20",
  "createdAt": "2025-08-15T13:30:00"
}
```

**Error Response (400 Bad Request):**
```json
"Todo Not found in this ID 999"
```

#### Update Todo (PUT /api/todos/1)
**Request Body:**
```json
{
  "id": 1,
  "title": "Updated Task Title",
  "description": "Updated description with new details",
  "status": "COMPLETED",
  "dueDate": "2025-08-20",
  "createdAt": "2025-08-15T13:30:00"
}
```

**Success Response (200 OK):**
```json
"Todo updated successfully: Todo [id=1, title=Updated Task Title, description=Updated description with new details, status=COMPLETED, dueDate=2025-08-20, createdAt=2025-08-15T13:30:00]"
```

**Error Response (400 Bad Request):**
```json
"Todo not found in this ID 999"
```

#### Delete Todo (DELETE /api/todos/1)
**Success Response (200 OK):**
```json
"Task deleted successfully..!"
```

**Error Response (400 Bad Request):**
```json
"Task not found in this ID 999"
```

## 🛡️ Exception Handling

This API includes comprehensive exception handling:

### Custom Exceptions
- **TodoNotFoundException**: Thrown when a todo item is not found
- **Global Exception Handler**: Handles all exceptions consistently

### Error Response Format
All error responses return:
- **HTTP Status Code**: 400 (Bad Request) for TodoNotFoundException
- **Error Message**: Descriptive message explaining the error
- **Content-Type**: `text/plain`

### Example Error Scenarios
1. **Getting non-existent todo**: `GET /api/todos/999` → "Todo Not found in this ID 999"
2. **Updating non-existent todo**: `PUT /api/todos/999` → "Todo not found in this ID 999"
3. **Deleting non-existent todo**: `DELETE /api/todos/999` → "Task not found in this ID 999"

## 🧪 Testing with Postman

### 1. Set up Postman Collection
- **Base URL**: `http://localhost:8080/api`
- **Headers**: `Content-Type: application/json` (for POST/PUT requests)

### 2. Test Scenarios

#### Happy Path Testing
1. **Create a todo**: `POST /todos` (with valid JSON)
2. **Get all todos**: `GET /todos`
3. **Get specific todo**: `GET /todos/1`
4. **Update todo**: `PUT /todos/1` (with valid JSON)
5. **Delete todo**: `DELETE /todos/1`

#### Error Path Testing
1. **Get non-existent todo**: `GET /todos/999` → Should return 400 with error message
2. **Update non-existent todo**: `PUT /todos/999` → Should return 400 with error message
3. **Delete non-existent todo**: `DELETE /todos/999` → Should return 400 with error message

## 🗃 Database Schema

The application automatically creates a `todo` table with the following structure:

```sql
CREATE TABLE todo (
    ID INT PRIMARY KEY AUTO_INCREMENT,
    Title VARCHAR(255) NOT NULL,
    Description TEXT NOT NULL,
    Status VARCHAR(255) NOT NULL,
    DueDate DATE NOT NULL,
    CreatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL
);
```

## 📁 Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/project/TodoList_API/
│   │       ├── controller/
│   │       │   └── TodoController.java           # REST endpoints
│   │       ├── service/
│   │       │   └── TodoService.java              # Business logic
│   │       ├── serviceInterface/
│   │       │   └── TodoServiceInterface.java     # Service contract
│   │       ├── repository/
│   │       │   └── TodoRepository.java           # Data access layer
│   │       ├── entity/
│   │       │   └── TodoEntity.java               # JPA entity
│   │       ├── dto/
│   │       │   └── Todo.java                     # Data transfer object
│   │       ├── exceptions/
│   │       │   ├── TodoNotFoundException.java    # Custom exception
│   │       │   └── GlobalExceptionHandler.java   # Global exception handler
│   │       └── TodoListApiApplication.java       # Main application
│   └── resources/
│       └── application.properties                # Configuration
└── test/                                         # Test files
```

## ⚙️ Configuration Options

### Database Settings
```properties
# For development (recreates table on each restart)
spring.jpa.hibernate.ddl-auto=create-drop

# For production (only updates existing schema)
spring.jpa.hibernate.ddl-auto=update
```

### Logging
```properties
# Show SQL queries in console
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Set log level
logging.level.org.springframework.web=DEBUG
logging.level.com.project.TodoList_API=DEBUG
```

## 🐛 Troubleshooting

### Common Issues

1. **MySQL Connection Error:**
   - Ensure MySQL is running on port 3306
   - Verify username/password in application.properties
   - Check if database exists

2. **Port Already in Use:**
   - Change port in application.properties: `server.port=8081`

3. **Exception handling not working:**
   - Ensure `@ControllerAdvice` class is in the correct package
   - Verify custom exceptions extend `RuntimeException`

4. **404 on endpoints:**
   - Check that all method braces are properly closed
   - Verify Spring Boot can scan the controller package

## 🔍 HTTP Status Codes

| Status Code        | Description        | When Used                  |
|--------------------|--------------------|----------------------------|
| 200 OK             | Request successful | GET, PUT, DELETE (success) |
| 201 CREATED        | Resource created   | POST (success)             |
| 400 BAD REQUEST    | Client error       | TodoNotFoundException      |
| 404 NOT FOUND      | Endpoint not found | Invalid URL                |
| 500 INTERNAL ERROR | Server error       | Unexpected exceptions      |

## 🚦 Future Enhancements

- [ ] Add input validation with `@Valid` annotations
- [ ] Implement user authentication with JWT
- [ ] Add pagination for todo lists
- [ ] Include todo categories/tags
- [ ] Add search functionality with filters
- [ ] Implement soft delete functionality
- [ ] Add API versioning
- [ ] Include comprehensive unit and integration tests
- [ ] Add Swagger/OpenAPI documentation
- [ ] Docker containerization
- [ ] Add logging with different levels
- [ ] Implement caching with Redis

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Sathishkumar S**
- GitHub: [SmilyPrince] (https://github.com/SmilyPrince)
- LinkedIn: [Sathishkumar S](https://linkedin.com/in/sathishkumar27)
- Email: smilysathishkumar@gmail.com

## 🙏 Acknowledgments

- Spring Boot Documentation
- Hibernate/JPA Documentation
- MySQL Documentation
- Maven Documentation
- Spring Boot Exception Handling Best Practices

---

**⭐ Star this repository if you found it helpful!**

**Happy Coding! 🚀**
