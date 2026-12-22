# Student Management System

A full-stack Student Management System developed using **React.js, Java, Spring Boot, and MySQL**. This project demonstrates REST API development, database integration, and communication between frontend and backend applications.

## 🚀 Technologies Used

### Frontend
- React.js
- JavaScript
- HTML5
- CSS3
- Axios
- React Router

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- RESTful APIs
- Maven
- Lombok

### Database
- MySQL

### Development Tools
- Git and GitHub
- Visual Studio Code
- IntelliJ IDEA

## ✨ Backend Features

- Create student records.
- Retrieve student details by ID.
- Retrieve all student records.
- Update existing student information.
- Delete student records.
- Handle missing student records using custom exceptions.
- Transfer data using DTOs.
- Map between DTO and Entity objects.
- Integrate MySQL using Spring Data JPA.

## 🔗 REST API Endpoints

Base URL: `/api/students`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Create a student |
| GET | `/api/students` | Retrieve all students |
| GET | `/api/students/{id}` | Retrieve a student by ID |
| PUT | `/api/students/{id}` | Update student details |
| DELETE | `/api/students/{id}` | Delete a student |

## 🗄️ Database Structure

**Table Name:** `students`

| Column | Data Type | Constraints |
|---|---|---|
| id | BIGINT | Primary Key, Auto Increment |
| first_name | VARCHAR | |
| last_name | VARCHAR | |
| email | VARCHAR | NOT NULL, UNIQUE |

## 🏗️ Backend Architecture

The backend follows a layered architecture:

```text
sms-backend/
    |
    └── src/main/java/
          |
          └── surya.project.sms_backend/
                |
                ├── controller/
                |     └── StudentController
                |
                ├── service/
                |     ├── StudentService
                |     └── StudentServiceImpl
                |
                ├── repository/
                |     └── StudentRepository
                |
                ├── entity/
                |     └── Student
                |
                ├── dto/
                |     └── StudentDto
                |
                ├── mapper/
                |     └── StudentMapper
                |
                └── exception/
                      └── ResourceNotFoundException
```

## ⚙️ Installation and Setup

### Prerequisites

- Java JDK
- Node.js and npm
- MySQL Server
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/surya302k-lang/student-management-system.git
```

### 2. Configure MySQL

- Start your MySQL server.
- Create a database for the project.
- Configure the database URL, username, and password in `sms-backend/src/main/resources/application.properties`.

**Note:** The `application.properties` file is excluded from this repository to protect database credentials.

### 3. Run the Backend

Open a terminal:

```bash
cd sms-backend
```

Run the Spring Boot application:

```bash
.\mvnw.cmd spring-boot:run
```

### 4. Run the Frontend

Open another terminal:

```bash
cd sms-frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

Open the local URL displayed in the terminal.

## 📚 Concepts Practiced

- Java Object-Oriented Programming
- Spring Boot application development
- REST API design and implementation
- CRUD operations
- Spring Data JPA and Hibernate
- DTO and Entity mapping
- Layered application architecture
- MySQL database integration
- React frontend and backend integration

## 👨‍💻 Developer

**Surya**

GitHub: [surya302k-lang](https://github.com/surya302k-lang)

Project Repository: [Student Management System](https://github.com/surya302k-lang/student-management-system)
