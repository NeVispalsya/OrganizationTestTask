# Organization Employee Management System

A simple employee management web application built with **Java**, **Spring Boot**, **Spring Data JPA**, **Thymeleaf**, and **MySQL**.

The application allows users to create, edit, delete, and browse employees with pagination and filtering support. Employee salary is calculated automatically based on the selected position.

---

# Features

## Employee Management

- Create employee
- Update employee
- Delete employee
- View employee list

## Automatic Salary Calculation

Salary is calculated automatically according to the employee's position.

| Position | Salary |
|----------|--------|
| Trainee | 500 |
| Junior | 800 |
| Middle | 1500 |
| Senior | 3000 |
| Principal | 5000 |

---

## Filtering

Employees can be filtered by:

- Full name
- Position

Examples:

```
?filter=John
```

```
?filter=Junior
```

---

## Pagination

The application uses Spring Data JPA pagination.

Supported parameters:

```
?page=0
```

```
?size=10
```

Example:

```
/employee/employees?page=1&size=5
```

---

# Technologies

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Thymeleaf
- MySQL
- Lombok
- Maven

---

# Project Structure

```
src
├── controller
├── service
├── repository
├── entity
├── dto
├── exception
└── resources
    ├── templates
    └── application.properties
```

---

# Employee Entity

The application stores the following employee information:

- ID
- Full Name
- Position
- Birthday
- Salary
- Created Date

---

# Application Endpoints

## Home Page

```
GET /employee/
```

## Employee List

```
GET /employee/employees
```

## Create Employee

```
POST /employee/create
```

## Update Employee

```
POST /employee/update
```

## Delete Employee

```
POST /employee/delete/{id}
```

---

# Database Configuration

Configure your MySQL connection inside:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/organization
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Create the database before running the application:

```sql
CREATE DATABASE organization;
```

---

# SQL Tasks

### Select all employees

```sql
SELECT * FROM employee;
```

### Employees with salary greater than 1500

```sql
SELECT *
FROM employee
WHERE salary > 1500;
```

### Delete employees older than 70 years

```sql
DELETE FROM employee
WHERE birthday < DATE_SUB(CURDATE(), INTERVAL 70 YEAR);
```

### Update salary to 1500 where salary is lower

```sql
UPDATE employee
SET salary = 1500
WHERE salary < 1500;
```

---

# Running the Project

## Clone the repository

```bash
git clone <repository-url>
```

## Navigate to the project

```bash
cd OrganizationTestTask
```

## Create the MySQL database

```sql
CREATE DATABASE organization;
```

## Configure database credentials

Edit:

```
application.properties
```

## Run the application

Using Maven:

```bash
mvn spring-boot:run
```

Or run:

```
OrganizationTestTaskApplication
```

The application will be available at:

```
http://localhost:8080/employee/
```

---

# Implementation Details

- Layered architecture (Controller → Service → Repository)
- Spring Data JPA for database interaction
- Automatic salary calculation based on employee position
- Server-side filtering by employee name or position
- Pagination using Spring Data Pageable
- Automatic creation timestamp using `@CreatedDate`
- Global exception handling with `@RestControllerAdvice`

---

# Future Improvements

- Responsive UI
- Employee validation
- Unit and integration tests
- REST API version
- Authentication and authorization
- Docker support

---

# Author

Developed as a Java Junior Developer test assignment.