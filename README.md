# 🧩 Employee Management Backend System

Welcome to the **Employee Management Backend System** 🚀  
This repository contains a RESTful backend application built using **Spring Boot** to manage employees, departments, and reporting managers with proper relational integrity.

---

## 🔗 GitHub Repository

👉 https://github.com/AmanMomin2207/Backend-Assignment-Sankey-.git

---

## 🚀 About The Project

This backend service is designed to handle core employee management operations while following clean architecture and business rules.

It includes:
- 🔹 Employee and Department management  
- 🔹 Reporting manager hierarchy  
- 🔹 Relational database design with foreign keys  
- 🔹 RESTful APIs for CRUD operations  
- 🔹 Centralized exception handling  
- 🔹 Global request–response logging middleware  

---

## 🧠 Features

✔ RESTful APIs using Spring Boot  
✔ Employee–Department relational mapping  
✔ Self-referencing manager relationship  
✔ Business rule enforcement  
✔ ORM-based database access (JPA / Hibernate)  
✔ Global request–response logging  
✔ Proper HTTP status codes & error handling  

---

## 🛠️ Built With

- **Java**
- **Spring Boot**
- **Spring Data JPA (Hibernate)**
- **PostgreSQL**
- **Maven**

---

## 🗄 Database Design

### Employee Table
- id (Primary Key)
- first_name
- last_name
- email (Unique)
- department_id (Foreign Key)
- manager_id (Self-referencing, Nullable)
- created_at
- updated_at

### Department Table
- id (Primary Key)
- name (Unique)

---

## 📜 Business Rules Implemented

- Fetch employee details with:
  - Department name
  - Manager name (using joins)
- Deleting a manager:
  - Sets `manager_id = NULL` for subordinates
- Deleting a department:
  - Blocked if employees are assigned
- Foreign key constraints prevent orphan records

---

## 🌐 API Endpoints

### 👤 Employee APIs
- `POST /api/employees` – Create employee  
- `GET /api/employees` – Get all employees  
- `GET /api/employees/{id}` – Get employee by ID  
- `PUT /api/employees/{id}` – Update employee  
- `DELETE /api/employees/{id}` – Delete employee  

### 🏢 Department APIs
- `POST /api/departments` – Create department  
- `GET /api/departments` – Get all departments  
- `DELETE /api/departments/{id}` – Delete department (restricted if employees exist)  

---

## 🪵 Logging Middleware

✔ Global request–response logging implemented  
✔ Logs include:
- HTTP Method  
- API Endpoint  
- Response Status Code  
- Response Time  

---

## ⚠️ Exception Handling

- Centralized exception handling using `@RestControllerAdvice`
- Clean and meaningful error responses
- Proper HTTP status codes for failures

---

## 📁 Installation & Setup

To run this project locally:

1. **Clone the repository**

git clone https://github.com/AmanMomin2207/Backend-Assignment-Sankey-.git

2. **Navigate into the project**

cd Backend-Assignment-Sankey-


3. **Configure PostgreSQL**
Update application.properties:

spring.datasource.url=jdbc:postgresql://localhost:5432/employee_management
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update


4. **Run the application**

mvn spring-boot:run


5. **Server runs at:**

http://localhost:8080

## 🧪 Testing

APIs tested using Postman

CRUD operations verified

Database integrity validated

## 👨‍💻 Usage

This project can be used as:

A backend assignment submission

A reference for Spring Boot REST APIs

A sample project for relational database handling

## 📫 Contact

Aman Chandso Momin
📧 mominaman2207@gmail.com

🔗 GitHub: https://github.com/AmanMomin2207
