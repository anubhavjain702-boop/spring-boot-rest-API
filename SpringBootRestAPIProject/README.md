# Student Management REST API

A simple **Student Management REST API** built using **Java, Spring
Boot, Spring Data JPA, Hibernate, and MySQL**.

This project demonstrates how to build RESTful APIs and perform CRUD
operations with a relational database.

## 🚀 Features

-   Create a new student
-   Get all students
-   Get a student by ID
-   Update student details
-   Delete a student
-   MySQL database integration
-   Automatic table creation/update using Hibernate
-   REST API testing using Postman

## 🛠️ Technologies Used

  Technology        Purpose
  ----------------- ---------------------------------
  Java              Programming language
  Spring Boot       Backend framework
  Spring Data JPA   Database access
  Hibernate         ORM
  MySQL             Relational database
  Maven             Build and dependency management
  Postman           API testing
  Git & GitHub      Version control

## 📁 Project Structure

``` text
student-management-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/anubhav/restapi/
│   │   │       ├── controller/
│   │   │       │   └── StudentController.java
│   │   │       ├── entity/
│   │   │       │   └── Student.java
│   │   │       ├── repository/
│   │   │       │   └── studentrepository.java
│   │   │       └── SpringBootRestApiProjectApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## 🔗 API Endpoints

### 1. Get All Students

**GET**

``` text
http://localhost:8080/students
```

Returns a list of all students.

### 2. Get Student by ID

**GET**

``` text
http://localhost:8080/students/{id}
```

Example:

``` text
http://localhost:8080/students/1
```

### 3. Add Student

**POST**

``` text
http://localhost:8080/students/add
```

Request body:

``` json
{
  "name": "Anubhav Jain",
  "percentage": 77,
  "branch": "CSE-DS"
}
```

A successful request returns **HTTP 201 Created**.

### 4. Update Student

**PUT**

``` text
http://localhost:8080/students/update/{id}
```

Example:

``` text
http://localhost:8080/students/update/1
```

> Note: In the current implementation, the update method sets the
> student's name to `Aviral` and percentage to `98`. This can be
> customized to accept updated values through the request body.

### 5. Delete Student

**DELETE**

``` text
http://localhost:8080/students/delete/{id}
```

Example:

``` text
http://localhost:8080/students/delete/1
```

## 🗄️ Database Configuration

The application uses MySQL.

Example configuration:

``` properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_database
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Important:** Do not commit your real database password to GitHub.
Replace `YOUR_PASSWORD` with your local MySQL password.

Before running the application, create the database:

``` sql
CREATE DATABASE student_database;
```

Hibernate will create/update the `student` table automatically.

## ▶️ How to Run

### Prerequisites

Make sure you have:

-   Java JDK installed
-   Maven installed or Maven Wrapper available
-   MySQL Server installed and running
-   Postman (optional, for API testing)

### Steps

1.  Clone the repository:

``` bash
git clone https://github.com/anubhavjain702-boop/student-management-system.git
```

2.  Open the project in Eclipse, Spring Tool Suite, IntelliJ IDEA, or VS
    Code.

3.  Create the MySQL database:

``` sql
CREATE DATABASE student_database;
```

4.  Update `application.properties` with your MySQL username and
    password.

5.  Run the Spring Boot application.

6.  Test the APIs using Postman.

The application runs by default at:

``` text
http://localhost:8080
```

## 🧪 Example API Workflow

``` text
POST /students/add
        ↓
Student data is saved in MySQL
        ↓
GET /students
        ↓
All student records are returned
        ↓
PUT /students/update/{id}
        ↓
Student record is updated
        ↓
DELETE /students/delete/{id}
        ↓
Student record is removed
```

## 📸 Project Demonstration

The project can be tested using Postman and the student records can be
viewed directly in MySQL.

Recommended demonstration:

-   POST request to add a student
-   GET request to retrieve students
-   MySQL `student` table showing stored records

## 🎯 Learning Outcomes

Through this project, I gained practical experience with:

-   Building RESTful APIs using Spring Boot
-   Implementing CRUD operations
-   Using Spring Data JPA and Hibernate
-   Connecting Spring Boot with MySQL
-   Working with HTTP methods and status codes
-   Testing APIs using Postman
-   Managing a Java project with Maven
-   Using Git and GitHub for version control

## 🔮 Future Improvements

-   Add request validation
-   Use DTOs for API requests and responses
-   Add exception handling with `@ControllerAdvice`
-   Implement dynamic update requests using `@RequestBody`
-   Add Swagger/OpenAPI documentation
-   Add pagination and sorting
-   Add unit and integration tests
-   Rename `studentrepository` to `StudentRepository` to follow Java
    naming conventions

## 👨‍💻 Author

**Anubhav Jain**

B.Tech --- Computer Science & Engineering (Data Science)

## ⭐ Repository

GitHub: https://github.com/anubhavjain702-boop/student-management-system

If you find this project useful, feel free to ⭐ the repository.
