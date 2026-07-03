# 📝 Blogging Application REST API

A production-ready **Blogging Application** built using **Spring Boot**, **Spring Security (JWT Authentication)**, **Spring Data JPA**, and **MySQL**. The application provides secure REST APIs for user management, blog posts, categories, comments, image uploads, authentication, authorization, pagination, sorting, and API documentation using Swagger.

---

# 🚀 Features

### Authentication & Security
- JWT Authentication
- User Registration
- User Login
- Role-Based Authorization
- Password Encryption using BCrypt
- Spring Security Integration
- Secure REST APIs

---

### User Management
- Create User
- Update User
- Delete User
- Get User by ID
- Get All Users
- Assign Roles
- User Profile Management

---

### Category Management
- Create Category
- Update Category
- Delete Category
- Get Category by ID
- Get All Categories

---

### Blog Post Management
- Create Post
- Update Post
- Delete Post
- Get Post by ID
- Get All Posts
- Get Posts by Category
- Get Posts by User
- Search Posts by Title
- Upload Featured Image

---

### Comment Management
- Add Comment
- Update Comment
- Delete Comment
- Get Comments of a Post

---

### Image Upload
- Upload Blog Images
- Store Images on Server
- Retrieve Images

---

### Pagination & Sorting
The application supports complete pagination using Spring Data JPA.

Features include:

- Page Number
- Page Size
- Sorting
- Ascending Order
- Descending Order

Example

```
GET /api/posts?pageNumber=0&pageSize=5&sortBy=postId&sortDir=asc
```

---

### API Documentation

Swagger/OpenAPI integration allows testing every endpoint directly from the browser.

Includes:

- Request Body
- Response
- Authentication
- JWT Support

---

### Exception Handling

Global exception handling has been implemented.

Custom Exceptions include:

- ResourceNotFoundException
- ApiException
- Validation Errors
- Authentication Errors

---

# 🏗 Project Architecture

The project follows a clean layered architecture.

```
Controller
      ↓
Service Interface
      ↓
Service Implementation
      ↓
Repository
      ↓
Database
```

Project Structure

```
Controller
DTO
Entity
Repository
Service
Service Implementation
Security
Configuration
Exception
Payload
Resources
```

---

# 🛠 Technologies Used

- Java 17
- Spring Boot
- Spring MVC
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Swagger/OpenAPI
- BCrypt Password Encoder
- REST APIs

---

# 📂 Project Structure

```
src
 ├── main
 │   ├── java
 │   │    └── com.blog
 │   │
 │   ├── configuration
 │   ├── controller
 │   ├── entities
 │   ├── payloads
 │   ├── repositories
 │   ├── security
 │   ├── service
 │   ├── exceptions
 │   └── resources
 │
 └── test
```

---

# 🔐 JWT Authentication Flow

```
User Login
      │
      ▼
Authenticate User
      │
      ▼
Generate JWT Token
      │
      ▼
Client Stores Token
      │
      ▼
Send Token in Authorization Header
      │
      ▼
JWT Filter Validates Token
      │
      ▼
Access Protected APIs
```

Authorization Header

```
Authorization: Bearer YOUR_JWT_TOKEN
```

---

# 📚 REST APIs

## Authentication APIs

| Method | Endpoint |
|---------|----------|
| POST | /auth/login |
| POST | /auth/register |

---

## User APIs

| Method | Endpoint |
|---------|----------|
| POST | /users |
| GET | /users |
| GET | /users/{id} |
| PUT | /users/{id} |
| DELETE | /users/{id} |

---

## Category APIs

| Method | Endpoint |
|---------|----------|
| POST | /categories |
| GET | /categories |
| GET | /categories/{id} |
| PUT | /categories/{id} |
| DELETE | /categories/{id} |

---

## Post APIs

| Method | Endpoint |
|---------|----------|
| POST | /posts |
| GET | /posts |
| GET | /posts/{id} |
| PUT | /posts/{id} |
| DELETE | /posts/{id} |
| GET | /posts/user/{userId} |
| GET | /posts/category/{categoryId} |
| GET | /posts/search/{keyword} |

---

## Comment APIs

| Method | Endpoint |
|---------|----------|
| POST | /posts/{postId}/comments |
| DELETE | /comments/{commentId} |

---

# 📖 Pagination Example

```
GET /posts?pageNumber=0&pageSize=10
```

Sorting

```
GET /posts?pageNumber=0&pageSize=10&sortBy=title&sortDir=asc
```

Descending

```
GET /posts?pageNumber=0&pageSize=10&sortBy=createdDate&sortDir=desc
```

---

# 📷 Image Upload API

Upload image for a blog post.

```
POST /post/image/upload/{postId}
```

Retrieve image

```
GET /post/image/{imageName}
```

---

# 🗄 Database

Database used:

```
MySQL
```

ORM

```
Hibernate
```

Repository

```
Spring Data JPA
```

---

# ⚙ Configuration

Configure database in

```
application.properties
```

Example

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blog_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# ▶ Running the Project

Clone Repository

```bash
git clone https://github.com/your-username/BloggingApplication.git
```

Move into project

```bash
cd BloggingApplication
```

Run

```bash
mvn spring-boot:run
```

or

```bash
./mvnw spring-boot:run
```

---

# 📑 API Testing

You can test APIs using

- Postman
- Swagger UI

---

# ✨ Best Practices Used

- Layered Architecture
- DTO Pattern
- Repository Pattern
- Dependency Injection
- JWT Authentication
- Password Encryption
- RESTful APIs
- Global Exception Handling
- Pagination
- Sorting
- Image Upload
- Clean Code Principles
- Validation
- Role-Based Authorization

---

# 📌 Future Improvements

- Refresh Token
- Email Verification
- Password Reset
- Docker Support
- Unit Testing
- Integration Testing
- CI/CD Pipeline
- Cloud Deployment
- API Rate Limiting
- Logging Framework
- Caching using Redis

---

# 👨‍💻 Author

**Muhammad Bux Baloch**

Backend Java Developer

Skills:

- Java
- Spring Boot
- Spring Security
- JWT
- Hibernate
- Spring Data JPA
- REST APIs
- MySQL
- Maven
- Swagger/OpenAPI
- Git & GitHub

---
