# Microservices Project

Complete Spring Boot microservices project with Service Registry, Config Server, API Gateway, and three business services.

## Architecture

- **Service Registry (Eureka)** - Port 8084
- **Config Server** - Port 8888
- **API Gateway** - Port 8085
- **User Service** - Port 8081 (MongoDB)
- **Rating Service** - Port 8082 (PostgreSQL)
- **Hotel Service** - Port 8083 (PostgreSQL)

## Prerequisites

- Java 21
- Maven 3.8+
- MongoDB running on localhost:27017
- PostgreSQL running on localhost:5432
- PostgreSQL databases: `ratingdb`, `hoteldb`
- PostgreSQL username: `postgres`, password: `postgres`

## Setup

### 1. Database Setup

#### MongoDB
- Ensure MongoDB is running on `localhost:27017`
- Database `userdb` will be created automatically

#### PostgreSQL
Create two databases:
```sql
CREATE DATABASE ratingdb;
CREATE DATABASE hoteldb;
```

### 2. Config Server GitHub Repository

1. Create a GitHub repository for configuration files
2. Copy all files from `config-repo/` directory to your GitHub repository
3. Update `config-server/src/main/resources/application.yml` with your GitHub repository URL:
   ```yaml
   spring:
     cloud:
       config:
         server:
           git:
             uri: https://github.com/YOUR_USERNAME/microservices-config.git
   ```

### 3. Build Project

```bash
mvn clean install
```

## Startup Order

Start services in the following order:

1. **Service Registry** (Port 8084)
   ```bash
   cd service-registry
   mvn spring-boot:run
   ```

2. **Config Server** (Port 8888)
   ```bash
   cd config-server
   mvn spring-boot:run
   ```

3. **Hotel Service** (Port 8083)
   ```bash
   cd hotel-service
   mvn spring-boot:run
   ```

4. **Rating Service** (Port 8082)
   ```bash
   cd rating-service
   mvn spring-boot:run
   ```

5. **User Service** (Port 8081)
   ```bash
   cd user-service
   mvn spring-boot:run
   ```

6. **API Gateway** (Port 8085)
   ```bash
   cd api-gateway
   mvn spring-boot:run
   ```

## API Endpoints

### Through API Gateway (Port 8085)

- `POST http://localhost:8085/users` - Create user
- `GET http://localhost:8085/users/{id}` - Get user with ratings and hotels
- `GET http://localhost:8085/users` - Get all users

### Direct Service Access

#### User Service (Port 8081)
- `POST http://localhost:8081/users`
- `GET http://localhost:8081/users/{id}`
- `GET http://localhost:8081/users`

#### Rating Service (Port 8082)
- `POST http://localhost:8082/ratings`
- `GET http://localhost:8082/ratings/users/{userId}`
- `GET http://localhost:8082/ratings/hotels/{hotelId}`

#### Hotel Service (Port 8083)
- `POST http://localhost:8083/hotels`
- `GET http://localhost:8083/hotels/{hotelId}`
- `GET http://localhost:8083/hotels`

## Service Discovery

All services register with Eureka Server. Access Eureka Dashboard at:
- `http://localhost:8084`

## Resilience4j Features

User Service implements:
- **Circuit Breaker** - Prevents cascading failures
- **Retry** - Automatic retry with exponential backoff
- **Rate Limiter** - Limits number of calls per period

Fallback methods return empty/default values when services are unavailable.

## Technology Stack

- Java 21
- Spring Boot 3.2.0
- Spring Cloud 2023.0.0
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- Spring Cloud Config Server
- Spring Cloud OpenFeign
- Resilience4j 2.1.0
- MongoDB
- PostgreSQL
- Lombok
- Maven
