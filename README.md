# 🛒 Ecommerce Microservices Backend System

A production-ready Ecommerce Backend built using Spring Boot and Spring Cloud Microservices architecture.

This project demonstrates scalable backend architecture with service discovery, centralized gateway routing, JWT authentication, Swagger documentation, and Dockerized deployment.

---

## 🚀 Architecture Overview

Microservices Architecture with:

- Service Registry (Eureka)
- API Gateway
- Authentication Service (JWT)
- Product Service
- Inventory Service
- Order Service
- Payment Service

Each service is independently deployable and communicates via REST.

---

## 🏗️ Tech Stack

- Java 17
- Spring Boot 3
- Spring Cloud
- Eureka Service Registry
- Spring Cloud Gateway
- Spring Security + JWT
- Spring Data JPA
- MySQL
- Swagger OpenAPI (springdoc)
- Docker & Docker Compose
- Maven

---

## 🔐 Authentication & Authorization (auth-service)

The system uses a dedicated Authentication Service.

### Features:

- User Registration
- User Login
- JWT Token Generation
- Role-based Authorization (USER / ADMIN)
- Secure API access through API Gateway
- Swagger JWT Authorization support

JWT tokens are validated at the API Gateway level before routing requests to internal services.

---

## 🌐 Microservices List

### 1️⃣ Service Registry
- Registers all services
- Enables service discovery

### 2️⃣ API Gateway
- Centralized routing
- JWT validation
- Swagger aggregation
- Load balancing

### 3️⃣ Auth Service
- Register/Login APIs
- JWT token generation
- Role-based security

### 4️⃣ Product Service
- Create product
- Update product
- Get product
- Pagination support

### 5️⃣ Inventory Service
- Manage stock
- Check availability
- Update quantity

### 6️⃣ Order Service
- Place order
- Validate inventory
- Inter-service communication

### 7️⃣ Payment Service
- Simulated payment processing
- Order payment status handling

---

## 📘 API Documentation

Swagger UI available for each service.

Example:


All services are documented using OpenAPI 3.

---

## 🐳 Running with Docker

Make sure Docker is installed.

```bash
docker-compose up --build



