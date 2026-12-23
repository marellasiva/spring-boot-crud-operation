
<h1 align="center">Spring Boot CRUD REST API</h1>

<h3 align="center">
Application Management System Using Java and Spring Boot
</h3>

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot"/>
  <img src="https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white" alt="Hibernate"/>
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven"/>
  <img src="https://img.shields.io/badge/Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white" alt="Postman"/>
</p>

<p align="center">
  <a href="#-project-overview">Overview</a> •
  <a href="#-key-features">Features</a> •
  <a href="#-system-architecture">Architecture</a> •
  <a href="#-api-endpoints">API Endpoints</a> •
  <a href="#-api-screenshots">Screenshots</a> •
  <a href="#-installation-and-setup">Installation</a>
</p>

---

## 📌 Project Overview

The **Spring Boot CRUD REST API** is a backend learning project
that demonstrates the implementation of RESTful web services
using Java, Spring Boot, Spring Data JPA and Hibernate.

The application manages software application records, including
application names, versions and developer information.

It demonstrates the four fundamental database operations:

- **Create** – Add a new application.
- **Read** – Retrieve application records.
- **Update** – Modify existing application details.
- **Delete** – Remove an application record.

The project uses an H2 in-memory database and follows a
layered architecture to separate request handling, business
logic and data persistence.

This learning project is based on the original
[Spring Boot CRUD REST example by David Archanjo](https://github.com/davidarchanjo/spring-boot-crud-rest).

---

## 🎯 Project Objectives

- Understand RESTful API development using Spring Boot.
- Implement CRUD operations using Spring Data JPA.
- Understand layered backend architecture.
- Work with relational databases using Hibernate.
- Implement request validation.
- Understand HTTP methods and response status codes.
- Practice API testing using Postman.
- Explore unit testing using JUnit and Mockito.

---

## ✨ Key Features

| Feature | Description |
|---------|-------------|
| ➕ Create Application | Register a new application record |
| 📋 Retrieve Applications | Fetch all application records |
| 🔍 Search by ID | Retrieve an application using its unique ID |
| ✏️ Update Application | Modify an existing application |
| 🗑️ Delete Application | Remove an application record |
| ✅ Input Validation | Validate incoming request data |
| 💾 Database Integration | Store records using H2 and JPA |
| 🔄 Object Mapping | Map objects using ModelMapper |
| 🧪 Testing | Includes unit and integration test examples |
| 🌐 REST Architecture | Exposes HTTP endpoints for CRUD operations |

---

## 🛠️ Technology Stack

<p align="center">
  <img src="https://skillicons.dev/icons?i=java,spring,hibernate,maven,postman,git,github" alt="Technical Skills"/>
</p>

| Category | Technology |
|----------|------------|
| Programming Language | Java |
| Backend Framework | Spring Boot |
| Web Framework | Spring MVC |
| Database | H2 Database |
| Persistence | Spring Data JPA |
| ORM Framework | Hibernate |
| Build Tool | Apache Maven |
| API Testing | Postman |
| Unit Testing | JUnit 5 |
| Mocking Framework | Mockito |
| Object Mapping | ModelMapper |
| Code Generation | Lombok |
| Validation | Spring Boot Validation |
| Version Control | Git and GitHub |

---

## 🏗️ System Architecture

The application follows a layered architecture that separates
HTTP request handling, business logic and database operations.

```mermaid
flowchart TD
    A[Client / Postman] -->|HTTP Request| B[REST Controller]
    B --> C{Valid Request?}
    C -->|No| D[Validation Error]
    C -->|Yes| E[Service Layer]
    E --> F[Repository Layer]
    F --> G[(H2 Database)]
    G --> F
    F --> E
    E --> B
    B -->|HTTP Response| A

    style A fill:#2563eb,color:#ffffff
    style B fill:#15803d,color:#ffffff
    style C fill:#ca8a04,color:#ffffff
    style D fill:#dc2626,color:#ffffff
    style E fill:#7c3aed,color:#ffffff
    style F fill:#0891b2,color:#ffffff
    style G fill:#ea580c,color:#ffffff
```

### Architecture Components

| Layer | Responsibility |
|-------|----------------|
| Controller Layer | Handles HTTP requests and responses |
| Service Layer | Implements application business logic |
| Repository Layer | Performs database operations |
| Model Layer | Represents application data |
| DTO | Transfers data between application layers |
| Configuration | Manages application configuration |
| Exception Layer | Organizes exception-related components |
| Database Layer | Stores application records |

---

## ⚙️ Application Workflow

### Step 1 — Client Request

The client sends an HTTP request using Postman or another
REST API client.

### Step 2 — Controller Processing

The REST controller receives the request and validates
the incoming data where required.

### Step 3 — Business Logic

The service layer processes the request and applies
the necessary business logic.

### Step 4 — Database Operations

The repository layer communicates with the H2 database
using Spring Data JPA and Hibernate.

### Step 5 — Response Generation

The controller returns the appropriate HTTP response
and JSON data when applicable.

---

## 🌐 API Endpoints

### Base URL

```text
http://localhost:8080/api/v1/apps
```

| HTTP Method | Endpoint | Operation | Success Status |
|-------------|----------|-----------|----------------|
| POST | `/api/v1/apps` | Create application | 201 Created |
| GET | `/api/v1/apps` | Retrieve all applications | 200 OK |
| GET | `/api/v1/apps/{id}` | Retrieve application by ID | 200 OK |
| PUT | `/api/v1/apps/{id}` | Update application | 204 No Content |
| DELETE | `/api/v1/apps/{id}` | Delete application | 200 OK |

---

## 📋 API Documentation

### 1. Create Application

**HTTP Method:** POST

```text
http://localhost:8080/api/v1/apps
```

**Request Body**

```json
{
  "appName": "notes",
  "appVersion": "1.0.0",
  "devName": "Marella Siva"
}
```

**Expected Response**

```text
201 Created
```

The Location response header contains the URL of the
newly created application.

---

### 2. Retrieve All Applications

**HTTP Method:** GET

```text
http://localhost:8080/api/v1/apps
```

**Expected Response**

```text
200 OK
```

Returns a JSON array containing application records.

---

### 3. Retrieve Application by ID

**HTTP Method:** GET

```text
http://localhost:8080/api/v1/apps/1
```

**Expected Response**

```text
200 OK
```

If the requested application does not exist:

```text
404 Not Found
```

---

### 4. Update Application

**HTTP Method:** PUT

```text
http://localhost:8080/api/v1/apps/1
```

**Request Body**

```json
{
  "appName": "notes",
  "appVersion": "2.0.0",
  "devName": "Marella Siva"
}
```

**Expected Response**

```text
204 No Content
```

---

### 5. Delete Application

**HTTP Method:** DELETE

```text
http://localhost:8080/api/v1/apps/1
```

**Expected Response**

```text
200 OK
```

Use the ID returned when creating a disposable test record
instead of assuming that ID 1 exists.

---

## 📸 API Screenshots

The following Postman screenshots are included in the
original sample project and illustrate the CRUD workflow.

### ➕ Create Application

<p align="center">
  <img src="spring-boot-crud-rest-main/spring-boot-crud-rest-main/spring-boot-crud-rest-main/assets/createNewApp.jpg" width="850" alt="Create application using Postman"/>
</p>

### 📋 Retrieve All Applications

<p align="center">
  <img src="spring-boot-crud-rest-main/spring-boot-crud-rest-main/spring-boot-crud-rest-main/assets/getAllApps.jpg" width="850" alt="Retrieve all applications"/>
</p>

### 🔍 Retrieve Application by ID

<p align="center">
  <img src="spring-boot-crud-rest-main/spring-boot-crud-rest-main/spring-boot-crud-rest-main/assets/getAppById.jpg" width="850" alt="Retrieve application by ID"/>
</p>

### ✏️ Update Application

<p align="center">
  <img src="spring-boot-crud-rest-main/spring-boot-crud-rest-main/spring-boot-crud-rest-main/assets/updateApp.jpg" width="850" alt="Update application"/>
</p>

### 🗑️ Delete Application

<p align="center">
  <img src="spring-boot-crud-rest-main/spring-boot-crud-rest-main/spring-boot-crud-rest-main/assets/deleteApp.jpg" width="850" alt="Delete application"/>
</p>

### ⚠️ Application Not Found

<p align="center">
  <img src="spring-boot-crud-rest-main/spring-boot-crud-rest-main/spring-boot-crud-rest-main/assets/getAppById404.jpg" width="850" alt="404 Not Found response"/>
</p>

---

## 📂 Project Structure

The following structure represents the main Maven application
directory containing `pom.xml`.

```text
spring-boot-crud-rest-main/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── davidarchanjo/
│   │   │               ├── application/
│   │   │               ├── builder/
│   │   │               ├── config/
│   │   │               ├── controller/
│   │   │               ├── exception/
│   │   │               ├── model/
│   │   │               ├── repository/
│   │   │               └── service/
│   │   │                   └── impl/
│   │   │
│   │   └── resources/
│   │       └── application.yml
│   │
│   └── test/
│       └── java/
│
├── assets/
├── pom.xml
└── README.md
```

### Important Components

| File or Directory | Purpose |
|-------------------|---------|
| `AppController.java` | Handles REST API requests |
| `AppService.java` | Defines service operations |
| `AppServiceImpl.java` | Implements business logic |
| `repository/` | Database access operations |
| `model/` | Application data models |
| `config/` | Spring configuration |
| `application.yml` | Application settings |
| `pom.xml` | Maven dependencies and build configuration |
| `assets/` | API demonstration screenshots |

---

## 💾 Database Configuration

The project uses an **H2 In-Memory Database** for
development and testing.

### Database Characteristics

- Lightweight relational database.
- Does not require a separate database server.
- Supports SQL queries.
- Integrates with Spring Data JPA.
- Suitable for development and testing.
- Uses temporary in-memory storage.

The application configuration uses automatic schema
creation and removal through Hibernate.

Application data should be treated as temporary.

---

## 📋 Prerequisites

Ensure the following tools are available:

- Java Development Kit
- Apache Maven
- Git
- Postman
- Eclipse, IntelliJ IDEA or Spring Tool Suite

### Current Build Configuration

| Component | Configured Version |
|-----------|-------------------|
| Java Target | 24 |
| Spring Boot | 2.5.3 |
| Lombok | 1.18.20 |
| ModelMapper | 2.3.5 |
| Maven Compiler Plugin | 3.11.0 |

The compatibility of the configured Java version with
the existing Spring Boot and Lombok dependencies requires
verification before running the project.

---

## 💻 Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/marellasiva/spring-boot-crud-operation.git
```

### 2. Navigate to the Repository

```bash
cd spring-boot-crud-operation
```

### 3. Navigate to the Maven Project

```bash
cd spring-boot-crud-rest-main/spring-boot-crud-rest-main/spring-boot-crud-rest-main
```

### 4. Verify Java Installation

```bash
java -version
```

### 5. Verify Maven Installation

```bash
mvn -version
```

### 6. Build the Project

```bash
mvn clean install
```

### 7. Run the Application

```bash
mvn spring-boot:run
```

After successful startup, access the API using:

```text
http://localhost:8080/api/v1/apps
```

---

## 🧪 Testing

The project includes examples of backend testing using:

- JUnit 5
- Mockito
- Spring Boot Test
- Hamcrest

### Run Tests

```bash
mvn test
```

### Suggested Testing Scenarios

| Test Case | Expected Result |
|-----------|-----------------|
| Create a valid application | 201 Created |
| Retrieve all applications | 200 OK |
| Retrieve an existing application | 200 OK |
| Retrieve a missing application | 404 Not Found |
| Update an existing application | 204 No Content |
| Update a missing application | 404 Not Found |
| Delete an existing application | 200 OK |
| Retrieve a deleted application | 404 Not Found |

These are expected results based on the controller
implementation. Actual execution results should be
verified locally.

---

## 📬 API Testing with Postman

1. Start the Spring Boot application.
2. Open Postman.
3. Create a new HTTP request.
4. Select the required HTTP method.
5. Enter the corresponding API endpoint.
6. For POST and PUT requests, select Body → Raw → JSON.
7. Enter the request body.
8. Click Send.
9. Verify the response status and response body.

### Recommended Testing Order

```mermaid
flowchart TD
    A[Create Application] --> B[Retrieve All Applications]
    B --> C[Retrieve by ID]
    C --> D[Update Application]
    D --> E[Verify Updated Record]
    E --> F[Delete Test Application]
    F --> G[Verify 404 Response]

    style A fill:#15803d,color:#ffffff
    style B fill:#2563eb,color:#ffffff
    style C fill:#2563eb,color:#ffffff
    style D fill:#ca8a04,color:#ffffff
    style E fill:#0891b2,color:#ffffff
    style F fill:#dc2626,color:#ffffff
    style G fill:#7c3aed,color:#ffffff
```

---

## 📚 HTTP Status Codes

| Status Code | Meaning |
|-------------|---------|
| 200 OK | Request completed successfully |
| 201 Created | New resource created successfully |
| 204 No Content | Operation completed without a response body |
| 400 Bad Request | Invalid request data |
| 404 Not Found | Requested resource does not exist |
| 500 Internal Server Error | Unexpected server-side error |

---

## 💡 Technical Concepts Demonstrated

- Core Java
- Object-Oriented Programming
- Spring Boot Framework
- Spring MVC
- RESTful Web Services
- Dependency Injection
- Inversion of Control
- Spring Data JPA
- Hibernate ORM
- CRUD Operations
- Database Integration
- Exception Handling
- Request Validation
- Data Transfer Objects
- Object Mapping
- Maven Dependency Management
- Unit Testing
- API Testing

---

## 🚀 Future Enhancements

- [ ] Upgrade Spring Boot and Java dependencies
- [ ] Integrate MySQL or PostgreSQL
- [ ] Implement Spring Security
- [ ] Add JWT-based authentication
- [ ] Implement role-based authorization
- [ ] Add pagination and sorting
- [ ] Implement search functionality
- [ ] Integrate Swagger and OpenAPI
- [ ] Add Docker support
- [ ] Configure GitHub Actions
- [ ] Develop a React frontend
- [ ] Deploy the application to a cloud platform

---

## 🔧 Troubleshooting

### Application fails to start

- Verify Java and Maven installation.
- Check dependency compatibility.
- Review the application console logs.
- Confirm that port 8080 is available.

### Maven build failure

- Verify the Java compiler version.
- Check the `pom.xml` configuration.
- Reload Maven dependencies.
- Review the first compilation error.

### API returns 404

- Verify the endpoint URL.
- Confirm that the application is running.
- Check whether the requested application ID exists.
- Verify the HTTP request method.

---

## 🙏 Acknowledgements

This repository is based on the Spring Boot CRUD REST
learning project originally developed by David Archanjo.

- [Original Repository](https://github.com/davidarchanjo/spring-boot-crud-rest)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Hibernate](https://hibernate.org/)
- [Postman](https://www.postman.com/)

---

## 👨‍💻 Repository Owner

### Marella Siva

MCA Student | Java Full Stack Developer

Dayananda Sagar University, Bengaluru

<p>
  <a href="https://github.com/marellasiva"><img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/></a>
  <a href="https://www.linkedin.com/in/marellasiva/"><img src="https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white" alt="LinkedIn"/></a>
  <a href="https://marellasiva.github.io/"><img src="https://img.shields.io/badge/Portfolio-2EA44F?style=for-the-badge&logo=googlechrome&logoColor=white" alt="Portfolio"/></a>
</p>

---

<p align="center">
  <b>Learning Java backend development through practical REST API implementation.</b>
</p>
