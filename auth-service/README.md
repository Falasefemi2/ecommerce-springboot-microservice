# Auth Service

This is the authentication and authorization service for the ecommerce project. It is a Spring Boot application that provides REST APIs for user registration and login.

## Features

- User registration
- User login with email and password
- JWT-based authentication
- Password encoding

## Technologies Used

- **Java 21**
- **Spring Boot 3.5.5**
- **Spring Security** for authentication and authorization
- **Spring Data JPA** for database access
- **MySQL** as the database
- **Maven** for dependency management
- **Lombok** to reduce boilerplate code
- **ModelMapper** for object mapping
- **jjwt** for JWT creation and validation

## API Endpoints

The following are the available API endpoints:

### Register

- **URL:** `/api/auth/register`
- **Method:** `POST`
- **Request Body:**
  ```json
  {
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "password": "password123"
  }
  ```
- **Description:** Registers a new user in the system.

### Login

- **URL:** `/api/auth/login`
- **Method:** `POST`
- **Request Body:**
  ```json
  {
    "email": "john.doe@example.com",
    "password": "password123"
  }
  ```
- **Description:** Authenticates a user and returns a JWT token.

## Getting Started

To get a local copy up and running, follow these simple steps.

### Prerequisites

- JDK 21
- Maven
- MySQL

### Installation

1. **Clone the repo**
   ```sh
   git clone https://github.com/Falasefemi2/ecommerce-springboot-microservice.git
   ```
2. **Navigate to the auth-service directory**
   ```sh
   cd ecommerce-springboot/auth-service
   ```
3. **Install Maven dependencies**
   ```sh
   mvn install
   ```
4. **Create the database**
   - Create a MySQL database named `authdb`.
5. **Configure the application**
   - Open `src/main/resources/application.properties` and update the database credentials if necessary.
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```
   - You can also change the JWT secret and expiration time in the same file.
   ```properties
   app.jwt.secret=your_jwt_secret
   app.jwt.expiration=your_jwt_expiration_in_ms
   ```
6. **Run the application**
   ```sh
   mvn spring-boot:run
   ```
   The application will be available at `http://localhost:8081`.

## Project Structure

```
auth-service
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── femmie
│   │   │           └── auth_service
│   │   │               ├── controller
│   │   │               ├── dto
│   │   │               ├── exceptions
│   │   │               ├── model
│   │   │               ├── repository
│   │   │               ├── security
│   │   │               └── service
│   │   └── resources
│   │       └── application.properties
│   └── test
└── pom.xml
```

- **`controller`**: Contains the REST API controllers.
- **`dto`**: Contains the Data Transfer Objects.
- **`exceptions`**: Contains custom exception classes.
- **`model`**: Contains the JPA entity classes.
- **`repository`**: Contains the Spring Data JPA repositories.
- **`security`**: Contains the Spring Security configuration and JWT related classes.
- **`service`**: Contains the business logic.

## Error Handling

The application uses a set of custom exceptions to handle common errors:

- **`EmailAlreadyExistsException`**: Thrown when a user tries to register with an email that already exists in the database.
- **`InvalidCredentialsException`**: Thrown when a user tries to log in with invalid credentials.
- **`UserNotFoundException`**: Thrown when a user is not found in the database.
