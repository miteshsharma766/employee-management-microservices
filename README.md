# Employee Management Microservices

A Spring Boot Microservices project demonstrating service discovery, centralized configuration, API Gateway, and inter-service communication using OpenFeign.

## 🚀 Tech Stack

- Java 21
- Spring Boot 4.x
- Spring Cloud
- Spring Cloud Config Server
- Eureka Discovery Server
- Spring Cloud Gateway
- OpenFeign
- PostgreSQL
- Maven

## 📦 Microservices

- Config Server
- Eureka Discovery Server
- API Gateway
- Employee Service
- Department Service

## 🏗️ Architecture

```
                    Client
                       |
                  API Gateway
                       |
          -------------------------
          |                       |
 Employee Service         Department Service
          |
     OpenFeign Client
          |
 Department Service
          |
      PostgreSQL
```

## 📁 Project Structure

```
employee-management-microservices
│── api-gateway
│── config-server
│── discovery-server
│── employee-service
│── department-service
│── config-repo
```

## ✨ Features

- Centralized Configuration using Config Server
- Service Discovery using Eureka
- API Gateway Routing
- Inter-Service Communication using OpenFeign
- REST APIs
- CRUD Operations
- PostgreSQL Database
- Externalized Configuration

## ▶️ Run Order

1. Config Server (Port 8888)
2. Eureka Discovery Server (Port 8761)
3. Department Service (Port 8082)
4. Employee Service (Port 8081)
5. API Gateway (Port 8080)

## 🌐 API Endpoints

### Employee Service

- POST /employees
- GET /employees
- GET /employees/{id}
- PUT /employees/{id}
- DELETE /employees/{id}

### Department Service

- POST /departments
- GET /departments
- GET /departments/{id}
- PUT /departments/{id}
- DELETE /departments/{id}

## 📌 Future Enhancements

- Spring Security + JWT
- Resilience4j Circuit Breaker
- Docker
- Kubernetes
- Zipkin Distributed Tracing
- RabbitMQ / Kafka
- CI/CD using GitHub Actions

## 👨‍💻 Author

**Mitesh Sharma**

Java | Spring Boot | Microservices Developer
