# E-Commerce Website Backend

A robust, scalable RESTful API backend platform for an e-commerce application built using **Spring Boot**, **Spring Data JPA**, and **MySQL**. This backend handles core e-commerce business logic including product catalogs, user authentication, cart management, and order processing.

---

## 🚀 Features

- **User Management & Auth**: User registration, login, and secure role-based access control.
- **Product Catalog**: Full CRUD operations for managing e-commerce products, categories, and inventory levels.
- **Data Validation**: Request body validation using Hibernate Validator to ensure data integrity.
- **Database Persistence**: Automatic ORM mapping with Spring Data JPA and MySQL database.
- **Developer Tools**: Fast restarts and live reloads enabled via Spring Boot DevTools.

---

## 🛠️ Tech Stack & Dependencies

* **Java 17** (or your active version)
* **Spring Boot 4.0.5**
* **Spring Web**: To build REST APIs.
* **Spring Data JPA**: For seamless database interactions.
* **MySQL Driver**: To connect with the MySQL database.
* **Validation**: For input validation rules.
* **Apache Maven**: Dependency management and build automation.

---

## 📁 Project Structure

```text
src/
 ├── main/
 │    ├── java/
 │    │    └── e_com/demo/       # Base package (Fixed package naming)
 │    │         ├── controllers/ # REST Controllers (API Endpoints)
 │    │         ├── models/      # JPA Entities (Database tables)
 │    │         ├── repositories/# Data access layers
 │    │         └── services/    # Business logic layer
 │    └── resources/
 │         └── application.properties # Database & App configurations




 spring.application.name=demo
spring.datasource.url=jdbc:mysql://localhost:3306/YOUR_DATABASE_NAME
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true




# On Windows (Command Prompt/PowerShell)
mvnw.cmd spring-boot:run

# On Linux/macOS
./mvnw spring-boot:run
