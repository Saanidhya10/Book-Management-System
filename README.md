# 📚 Book Management System

A RESTful backend application built using **Java, Spring Boot, Spring Data JPA, and MySQL**.  
The project provides APIs to perform CRUD operations on books and demonstrates the basic architecture of a Spring Boot backend application.

## 🚀 Features

- Add a new book
- Fetch a book by title
- Fetch books by genre
- Optional filtering by author
- Limit the number of books returned
- Update an existing book
- Delete books
- Store book data in MySQL
- Test REST APIs using Postman

## 🛠️ Tech Stack

- **Java**
- **Spring Boot**
- **Spring Data JPA / Hibernate**
- **MySQL**
- **MySQL Workbench**
- **Postman**
- **IntelliJ IDEA**
- **Maven**

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
Client / Postman
       ↓
   Controller
       ↓
     Service
       ↓
   Repository
       ↓
     MySQL
```

### Layers

**Controller**  
Handles HTTP requests and exposes REST APIs.

**Service**  
Contains the application's business logic.

**Repository**  
Uses Spring Data JPA to communicate with the database.

**Entity**  
Represents the `Book` table in MySQL.

## 📁 Project Structure

```text
src
└── main
    └── java
        └── com.example.book.BookManagementApplication
            ├── controller
            │   └── BookController.java
            ├── service
            │   └── BookService.java
            ├── repository
            │   └── BookRepository.java
            ├── entity
            │   └── Book.java
            └── BookManagementApplication.java
```

## 📖 Book Entity

The `Book` entity contains the following fields:

| Field | Type | Description |
|---|---|---|
| `id` | Integer | Unique identifier |
| `title` | String | Book title |
| `author` | String | Author name |
| `genre` | String | Book genre |

Example:

```json
{
  "title": "Atomic Habits",
  "author": "James Clear",
  "genre": "Motivational"
}
```

## 🔌 API Endpoints

Base URL:

```text
http://localhost:8080/book/v1
```

### 1. Add a Book

**POST**

```text
/book/v1/addBook
```

Request body:

```json
{
  "title": "Atomic Habits",
  "author": "James Clear",
  "genre": "Motivational"
}
```

---

### 2. Get a Book by Title

**GET**

```text
/book/v1/getBook/{bookName}
```

Example:

```text
http://localhost:8080/book/v1/getBook/Atomic%20Habits
```

Example response:

```json
{
  "id": 2,
  "title": "Atomic Habits",
  "author": "James Clear",
  "genre": "Motivational"
}
```

---

### 3. Get Books by Genre

**GET**

```text
/book/v1/getBooksByGenre
```

Query parameters:

```text
genre
limit
author (optional)
```

Example:

```text
http://localhost:8080/book/v1/getBooksByGenre?genre=Drama&limit=5
```

With optional author:

```text
http://localhost:8080/book/v1/getBooksByGenre?genre=Drama&limit=5&author=William%20Shakespeare
```

This endpoint demonstrates query parameters, filtering, optional parameters, and result limiting.

---

### 4. Update a Book

**PUT**

```text
/book/v1/updateBook
```

The book information is supplied to the API and the existing book is updated in the database.

---

### 5. Delete a Book

The project also supports deleting book records from the database.

> The exact endpoint and request format depend on the delete mapping implemented in the current controller.

## 🗄️ Database

The application uses **MySQL** as its relational database.

Example database:

```sql
CREATE DATABASE bookapp;
```

The main table is:

```text
book
```

with columns:

```text
id
author
genre
title
```

The database connection is configured through Spring Boot's `application.properties`.

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bookapp
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Do not commit real database passwords or other credentials to GitHub.**

## 🧪 Testing with Postman

All REST APIs can be tested using Postman.

Typical workflow:

```text
Start Spring Boot application
        ↓
Open Postman
        ↓
Select HTTP method
        ↓
Enter API URL
        ↓
Add Params / Body as required
        ↓
Send request
        ↓
Check JSON response
```

Example GET request:

```text
GET http://localhost:8080/book/v1/getBook/Atomic%20Habits
```

## ⚙️ How to Run the Project

### Prerequisites

Make sure you have installed:

- Java JDK
- IntelliJ IDEA (or another Java IDE)
- MySQL
- MySQL Workbench
- Postman
- Maven

### Step 1 — Clone the repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

### Step 2 — Open the project

Open the project in IntelliJ IDEA.

### Step 3 — Create the database

In MySQL:

```sql
CREATE DATABASE bookapp;
```

### Step 4 — Configure database credentials

Update `application.properties` with your local MySQL username and password.

### Step 5 — Run the application

Run:

```text
BookManagementApplication.java
```

The application should start on:

```text
http://localhost:8080
```

### Step 6 — Test the APIs

Use Postman to send requests to the endpoints described above.

## 🧠 Concepts Practiced

This project helped me gain hands-on experience with:

- Java fundamentals
- Object-Oriented Programming
- Spring Boot
- REST APIs
- HTTP methods
- Controllers
- Services
- Repositories
- Dependency Injection
- Spring Data JPA
- Hibernate
- MySQL
- Database CRUD operations
- Query parameters
- Path variables
- JSON request/response handling
- Postman API testing
- Basic layered backend architecture

## 🔮 Future Improvements

Possible improvements for future versions:

- Add Spring Security
- Implement JWT authentication
- Add DTOs
- Add request validation
- Add global exception handling
- Add pagination and sorting
- Add Swagger/OpenAPI documentation
- Add unit and integration tests
- Add Docker support
- Add advanced search and filtering
- Add a frontend application

## 👨‍💻 Author

**Saanidhya Shahi**

B.Tech — Artificial Intelligence & Machine Learning

---

⭐ If you found this project useful, consider giving the repository a star!
