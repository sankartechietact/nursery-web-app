# 🌱 Nursery Management System

A full-stack Nursery Management Web Application built using Spring Boot, Thymeleaf, and MariaDB.  
This application helps manage nursery plants efficiently with a user-friendly web interface and complete CRUD functionality.

---

## 📌 Project Overview

The Nursery Management System is designed to manage plant details, categories, and users.  
It follows a layered architecture and uses Spring Boot for backend processing, Thymeleaf for frontend rendering, and MariaDB for data persistence.

---

## ✨ Features

- User Login & Logout  
- Role-based access (Admin / User)  
- Add, View, Update, and Delete Plants  
- Category Management  
- Dynamic UI using Thymeleaf  
- Form Validation  
- Exception Handling  
- Database Integration with MariaDB  

---

## 🛠️ Technologies Used

- Java  
- Spring Boot  
- Spring MVC  
- Spring Data JPA  
- Thymeleaf  
- Hibernate  
- MariaDB / MySQL  
- Maven  
- HTML, CSS, Bootstrap  

---

## 📂 Project Structure

src/main/java
 ├── controller
 ├── service
 ├── repository
 ├── entity
 └── exception

src/main/resources
 ├── templates
 ├── static
 └── application.properties

---

## ⚙️ Database Configuration

Update database details in:

src/main/resources/application.properties

Example:

spring.datasource.url=jdbc:mariadb://localhost:3306/nurserydb  
spring.datasource.username=root  
spring.datasource.password=yourpassword  

spring.jpa.hibernate.ddl-auto=update  
spring.jpa.show-sql=true  
spring.jpa.database-platform=org.hibernate.dialect.MariaDBDialect  

---

## ▶️ How to Run the Project

Step 1: Clone Repository

git clone <your-repository-url>

Step 2: Open in IDE

Open in IntelliJ / Eclipse / STS

Step 3: Create Database

CREATE DATABASE nurserydb;

Step 4: Run Application

Run as Spring Boot App  
or

mvn spring-boot:run

---

## 🌐 Application URL

http://localhost:8080

---

## 🔐 Security (If Implemented)

- BCrypt Password Encryption  
- Session Authentication  
- Role-based Authorization  

---

## 🧪 Testing

- Browser UI Testing  
- Postman API Testing  

---

## 🚀 Future Enhancements

- Online Plant Ordering  
- Payment Gateway  
- Email Notification  
- Admin Dashboard  
- Cloud Deployment  

---

