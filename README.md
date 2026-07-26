## Hotel Booking System

A RESTful Hotel Booking System built with **Spring Boot** that allows users to register, authenticate using JWT, browse hotels and rooms, and manage bookings.

This project is being developed as a production-style backend application following clean architecture principles with Spring Boot, Spring Security, JPA, PostgreSQL, Flyway, MapStruct, and Swagger.

---

## Features

### Authentication

* User Registration
* User Login
* JWT Token Generation
* Password Encryption using BCrypt
* Spring Security Authentication

### Hotel Management *(In Progress)*

* Create Hotel
* Update Hotel
* Delete Hotel
* View Hotels

### Room Management *(In Progress)*

* Add Rooms
* Update Room Details
* View Rooms by Hotel
* Check Room Availability

### Booking Management *(In Progress)*

* Book a Room
* View User Bookings
* Cancel Booking
* Prevent Overlapping Bookings

---

# Tech Stack

* Java 17
* Spring Boot 3
* Spring Security
* Spring Data JPA (Hibernate)
* PostgreSQL
* Flyway Migration
* JWT (JSON Web Token)
* MapStruct
* Lombok
* Swagger / OpenAPI
* Maven

---

# Project Structure

```text
src
 └── main
      ├── java
      │    └── hotel.booking.hotelmanage
      │         ├── config
      │         ├── controller
      │         ├── dto
      │         ├── entity
      │         ├── mapper
      │         ├── repository
      │         ├── service
      │         └── HotelmanageApplication.java
      │
      └── resources
           ├── application.yml
           └── db
                └── migration
```

---

# Database

PostgreSQL is used as the database.

Current tables:

* users
* hotels
* rooms
* bookings
* flyway_schema_history

Database migrations are managed using **Flyway**.

---

# Authentication

Authentication is implemented using **JWT (JSON Web Token)**.

Workflow:

1. Register a new user
2. Login with email and password
3. Receive JWT Token
4. Send the token in the Authorization header

```text
Authorization: Bearer <JWT_TOKEN>
```

---

# API Documentation

Swagger UI:

```
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON:

```
http://localhost:8080/v3/api-docs
```

---

# Running the Project

## Clone the repository

```bash
git clone https://github.com/shalinik1711/hotel-booking-system.git
```

## Navigate to the project

```bash
cd hotel-booking-system
```

## Configure PostgreSQL

Update `application.yml` with your PostgreSQL username and password.

## Run Flyway migrations

Flyway runs automatically when the application starts.

## Start the application

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

---

# Current Endpoints

## Authentication

 Method | Endpoint     
 POST   | /auth/register
 POST   | /auth/login    

---

# Planned Features

* JWT Authentication Filter
* Role-Based Authorization (Admin / Guest)
* Hotel CRUD APIs
* Room CRUD APIs
* Booking APIs
* Booking Validation
* Global Exception Handling
* Input Validation
* Unit Testing
* Docker Support
* CI/CD Pipeline

---

# Author

**Shalini Kumari**

GitHub:
https://github.com/shalinik1711
