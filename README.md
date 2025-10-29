# 📚 Library Management System (Spring Boot + PostgreSQL)

A **Library Management System** built using **Spring Boot**, **Spring Data JPA**, and **PostgreSQL**.  
This project demonstrates how to design clean REST APIs, implement proper service layering, and handle exceptions using both **custom exceptions** and a **global exception handler**.

---

## 🚀 Features

- ✅ REST APIs for managing **Users** and **Books**
- ✅ Many-to-Many relationship between `User` and `Book`
- ✅ Custom Exception Handling (`BookSerException`, `UserSerException`)
- ✅ Global Exception Handling using `@ControllerAdvice`
- ✅ Code simplification with **Lombok annotations (@Getter, @Setter)**
- ✅ Input validation and meaningful error responses
- ✅ Database integration with **PostgreSQL**
- ✅ Clean, maintainable service and repository layers

---

## 🧩 Project Structure

com.example.demo
│
├── Controller
│ ├── BookController.java
│ └── UserController.java
│
├── Entity
│ ├── Book.java
│ └── User.java
│
├── Repo
│ ├── BookRepo.java
│ └── UserRepo.java
│
├── Service
│ ├── BookService.java
│ └── UserService.java
│
├── Exception
│ ├── BookSerException.java
│ ├── UserSerException.java
│ └── GlobalExceptionHandler.java
│
└── DemoApplication.java


---

## ⚙️ Tech Stack

| Component | Technology |
|------------|-------------|
| Backend Framework | Spring Boot |
| ORM | Hibernate / JPA |
| Database | PostgreSQL |
| Build Tool | Maven |
| Language | Java |
| Utility | Lombok |
| Testing | Postman |

---

## 🧩 Relationship Mapping

- **User ↔ Book** → Many-to-Many Relationship  
- One user can have multiple books  
- One book can belong to multiple users  

A join table `user_book` is automatically created to handle the relationship.

---

## 🔗 API Endpoints

### 📘 **Book Controller**

| HTTP Method | Endpoint | Description |
|--------------|-----------|-------------|
| `POST` | `/addbook` | Add a new book |
| `GET` | `/book/bId/{bId}` | Get book by ID |
| `GET` | `/book/authorName/{authorName}` | Get books by author name |
| `GET` | `/book/name/{name}` | Get books by name |
| `GET` | `/books` | Get all books |
| `DELETE` | `/deletebook/{bId}` | Delete book by ID |
| `GET` | `/assignuser/{uId}/{bId}` | Assign a user to a book |

---

### 👤 **User Controller**

| HTTP Method | Endpoint | Description |
|--------------|-----------|-------------|
| `POST` | `/user` | Add a new user |
| `GET` | `/getuser/uId/{uId}` | Get user by ID |
| `GET` | `/getuser/name/{name}` | Get user by name |
| `GET` | `/getuser/mobileNo/{mobileNo}` | Get user by mobile number |
| `GET` | `/users` | Get all users |
| `DELETE` | `/deleteuser/{uId}` | Delete user by ID |

---

## ⚠️ Exception Handling

This project includes **Custom Exceptions** and a **Global Exception Handler** for clean error management.

### 🔹 Custom Exceptions:
- `BookSerException`
- `UserSerException`

### 🔹 Global Exception Handler (`@ControllerAdvice`):
Handles custom exceptions and returns appropriate HTTP status and error message.

Example:
```java
@ExceptionHandler(BookSerException.class)
public ResponseEntity<String> handleBookException(BookSerException ex) {
    return new ResponseEntity<>(ex.getMessage(), ex.getStatus());
}

🛠️ Setup Instructions
1️⃣ Clone the Repository
git clone https://github.com/prerna-Katole123/Library-Management-System.git
cd Library-Management-System

2️⃣ Configure Database

Update your PostgreSQL configuration in application.properties:

spring.datasource.url=jdbc:postgresql://localhost:5432/librarydb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

3️⃣ Run the Application
mvn spring-boot:run

4️⃣ Test the APIs

Use Postman or any REST client to test the endpoints listed above.

📄 Example JSON Data
➕ Add User
{
  "name": "John Doe",
  "mobileNo": "9876543210",
  "address": "Pune"
}

➕ Add Book
{
  "name": "Java Programming",
  "authorName": "James Gosling",
  "pages": 450
}

💡 Key Learnings

Implemented many-to-many relationships in Spring Boot

Designed layered architecture (Controller → Service → Repository)

Applied custom & global exception handling

Used Lombok for clean code

Connected and tested with PostgreSQL
This project helped me strengthen my understanding of Spring Boot architecture and database relationships.
👩‍💻 Author

Prerna Katole
📍 Java | Spring Boot | Backend Developer
🔗 GitHub Profile[https://github.com/prerna-Katole123]

⭐ Acknowledgments

Special thanks to everyone who provided feedback and suggestions on improving this project — especially around Lombok usage and Exception Handling, which helped make the code cleaner and more professional.
