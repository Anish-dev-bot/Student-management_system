🏫 Student Management System

A modular, scalable backend system built using Spring Boot 4, Java 21, Jakarta Persistence, and MySQL.
This project implements a production-style backend for managing students, courses, and fee payments with a clean layered architecture, RESTful APIs, and best practices recommended for Java backend development.

✨ Key Highlights

Modern Tech Stack: Spring Boot 4, Java 21, MySQL, Jakarta JPA
Clean Architecture: Controller → Service → Repository
Entity-Driven: No DTOs, straightforward CRUD logic
Modular Design: Students, Courses, and Fees separated into independent layers
REST APIs: Fully structured endpoints for CRUD + association handling
Database-Ready: JPA/Hibernate with automatic schema updates

src/main/java/com/spring/sms
 ├── controller     # REST Controllers
 ├── service        # Business Logic Layer
 ├── repository     # JPA Repositories
 ├── model          # JPA Entities (Jakarta)
 └── StudentManagementApplication.java

| Component  | Technology                            |
| ---------- | ------------------------------------- |
| Language   | Java 21                               |
| Framework  | Spring Boot 4                         |
| ORM        | Jakarta Persistence (JPA + Hibernate) |
| Database   | MySQL                                 |
| Build Tool | Maven                                 |
| API Style  | REST                                  |

⚙️ Getting Started
1. Clone the Repository git clone https://github.com/<your-username>/Student_management_system.git
cd Student_management_system

2. Create the Database  CREATE DATABASE sms_db;

3. Configure Database Credentials
spring.datasource.url=jdbc:mysql://localhost:3306/sms_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

📘 Course APIs
| Method | Endpoint            | Description          |
| ------ | ------------------- | -------------------- |
| POST   | `/api/courses`      | Create a new course  |
| GET    | `/api/courses`      | Retrieve all courses |
| GET    | `/api/courses/{id}` | Get course by ID     |
| PUT    | `/api/courses/{id}` | Update course        |
| DELETE | `/api/courses/{id}` | Delete course        |

🎓 Student APIs
| Method | Endpoint                       | Description                    |
| ------ | ------------------------------ | ------------------------------ |
| POST   | `/api/students?courseId=`      | Create student & assign course |
| GET    | `/api/students`                | Retrieve all students          |
| GET    | `/api/students/{id}`           | Get student by ID              |
| PUT    | `/api/students/{id}?courseId=` | Update student                 |
| DELETE | `/api/students/{id}`           | Delete student                 |

💰 Fee APIs
| Method | Endpoint                        | Description               |
| ------ | ------------------------------- | ------------------------- |
| POST   | `/api/fees?studentId=`          | Record a fee transaction  |
| GET    | `/api/fees`                     | Retrieve all fee records  |
| GET    | `/api/fees/{id}`                | Get fee record by ID      |
| GET    | `/api/fees/student/{studentId}` | Fee history for a student |
| PUT    | `/api/fees/{id}?studentId=`     | Update fee record         |
| DELETE | `/api/fees/{id}`                | Delete fee record         |

🔧 Future Enhancements 
Add authentication (Spring Security + JWT)
Global exception handling with ControllerAdvice
Response models (DTO layer)
Pagination & sorting
React.js or Angular frontend integration
Docker containerization
Database migrations using Flyway
