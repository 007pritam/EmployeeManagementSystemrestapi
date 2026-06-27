# Employee Management System REST API

## Overview

Employee Management System REST API is a backend application built using Spring Boot. It provides RESTful APIs to perform Create, Read, Update, and Delete (CRUD) operations on employee records. The project follows a layered architecture using Controller, Service, and Repository layers.

## Features

* Create a new employee
* Retrieve all employees
* Retrieve an employee by ID
* Update employee details
* Delete an employee
* Global exception handling
* MySQL database integration
* RESTful API development using Spring Boot

## Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* REST API

## Project Structure

```
src
 ├── main
 │   ├── java
 │   │   └── com.employee
 │   │       ├── controller
 │   │       ├── entity
 │   │       ├── repository
 │   │       ├── service
 │   │       ├── serviceimpl
 │   │       └── exception
 │   └── resources
 │       └── application.properties
```

## API Endpoints

| Method | Endpoint        | Description        |
| ------ | --------------- | ------------------ |
| POST   | /employees      | Add Employee       |
| GET    | /employees      | Get All Employees  |
| GET    | /employees/{id} | Get Employee By ID |
| PUT    | /employees/{id} | Update Employee    |
| DELETE | /employees/{id} | Delete Employee    |

## Database

* MySQL
* Spring Data JPA
* Hibernate ORM

## Tools Used

* Eclipse IDE
* Postman
* Git
* GitHub

## Future Enhancements

* Swagger API Documentation
* Spring Security with JWT
* Role-Based Authentication
* Docker Support
* Unit Testing using JUnit

## Author

**Pritam Kar**

GitHub: https://github.com/007pritam
