# Employee Management System (Spring Boot)

A simple **Employee Management System** built using **Spring Boot** following a layered architecture approach.  
This project uses an **H2 in-memory database**, making it easy to run without any external database setup.

It was developed as a learning project to understand backend development, REST APIs, and database operations using Spring Boot.

---

## 📌 Features

- Create a new employee
- Retrieve all employees
- Retrieve employee by ID
- Update employee details
- Delete employee

---

## 🧱 Architecture

- Controller Layer → Handles HTTP requests  
- Service Layer → Business logic  
- Repository Layer → Database operations using Spring Data JPA  
- Entity Layer → Database model  

---

## 🛠️ Tech Stack

- Java  
- Spring Boot  
- Spring Data JPA  
- Hibernate  
- H2 Database (In-Memory)  
- Maven  

---

## 🗄️ Database (H2)

- In-memory database (no external setup required)  
- H2 Console: http://localhost:8080/h2-console  
- JDBC configuration is defined in `application.properties`  

---

## 🚀 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Add a new employee |
| PUT | `/employees/{id}` | Update an employee |
| DELETE | `/employees/{id}` | Delete an employee |

---

## ▶️ How to Run

```bash
git clone <repo-link>
cd <project-folder>
mvn spring-boot:run