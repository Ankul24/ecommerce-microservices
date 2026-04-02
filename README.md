# E-Commerce Microservices Platform

A modern, scalable E-Commerce platform built with Spring Boot microservices architecture and Angular frontend. This project demonstrates enterprise-level microservices patterns including service discovery, API gateway, JWT authentication, and distributed system design.

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Objective](#objective)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Microservices Overview](#microservices-overview)
- [API Flow](#api-flow)
- [Endpoints](#endpoints)
- [How to Run](#how-to-run)
- [Environment Variables](#environment-variables)
- [Features](#features)
- [Future Enhancements](#future-enhancements)

---

## 🎯 Project Overview

**Shop-IT** is a full-stack e-commerce platform featuring a microservices-based backend architecture with Spring Boot and a modern Angular frontend. The system supports both customer and admin functionalities including product management, shopping cart, order processing, authentication, and admin analytics.

---

## 🎯 Objective

- **Scalability**: Build a horizontally scalable system using microservices architecture
- **Security**: Implement JWT-based authentication and authorization
- **Service Discovery**: Enable dynamic service registration and discovery with Eureka
- **API Gateway**: Centralize routing and cross-cutting concerns (CORS, authentication)
- **Separation of Concerns**: Each microservice handles a specific business domain
- **Database Per Service**: Independent databases for each microservice
- **Modern UI/UX**: Responsive Angular frontend with Material Design

---

## 🛠️ Tech Stack

### Backend Technologies
- **Spring Boot 4.0.1** - Microservices framework
- **Spring Cloud Gateway** - API Gateway and routing
- **Spring Cloud Netflix Eureka** - Service discovery and registration
- **Spring Security** - Security framework with JWT authentication
- **Spring Data JPA** - Data persistence
- **Hibernate** - ORM framework
- **Maven** - Dependency management and build tool
- **Java 17** - Programming language

### Frontend Technologies
- **Angular 16** - Frontend framework
- **Angular Material** - UI component library
- **TypeScript** - Programming language
- **RxJS** - Reactive programming
- **HTTP Client** - API communication

### Database / Tools
- **MySQL** - Relational database (separate database per microservice)
- **Eclipse/IntelliJ IDEA** - IDE
- **Postman** - API testing
- **Git** - Version control

---

## 📁 Project Structure

```
Ecommerce/
├── Backend/
│   ├── service-registry/          # Eureka Server (Port: 8761)
│   ├── api-gateway/               # Spring Cloud Gateway (Port: 9005)
│   ├── auth-service/              # Authentication & Authorization (Port: 9001)
│   ├── product-service/           # Product Management (Port: 9002)
│   ├── cart-service/              # Shopping Cart (Port: 8083)
│   └── order-service/             # Order Processing (Port: 8084)
│
├── Frontend/
│   ├── src/
│   │   ├── app/
│   │   │   ├── admin/             # Admin module (dashboard, products, orders, analytics)
│   │   │   ├── customer/          # Customer module (cart, orders, products, wishlist)
│   │   │   ├── login/             # Login component
│   │   │   ├── signup/            # Signup component
│   │   │   ├── home/              # Home page
│   │   │   └── services/          # Shared services (auth, storage)
│   │   ├── assets/                # Static assets
│   │   └── index.html
│   ├── angular.json
│   ├── package.json
│   └── tsconfig.json
│
└── README.md
```

---

## 🔧 Microservices Overview

### **Service Registry (Eureka Server)**
Service discovery server that registers and maintains a list of all available microservices instances. Other services register themselves with Eureka and discover each other.

### **API Gateway**
Single entry point for all client requests. Handles routing, load balancing, CORS configuration, and can be extended for authentication middleware, rate limiting, and logging.

### **Auth Service**
Manages user authentication and authorization. Handles user registration, login, JWT token generation and validation. Stores user credentials and roles (ADMIN/CUSTOMER).

### **Product Service**
Manages product catalog operations including CRUD operations, product search, category management, and product images. Handles both public product viewing and admin product management.

### **Cart Service**
Manages shopping cart functionality including add/remove items, quantity updates, coupon application, and cart clearing. Provides cart operations for customers and coupon management for admins.

### **Order Service**
Handles order processing, order history, order status management, and order analytics. Supports both customer order operations and admin order management with status updates and analytics.

---

## 🔄 API Flow

### **Microservices Request Flow**

```
┌─────────────┐
│   Angular   │
│  (Port 4200)│
└──────┬──────┘
       │ HTTP Request
       │ (with JWT Token)
       ▼
┌─────────────────┐
│   API Gateway   │
│   (Port 9005)   │
│                 │
│  - Route Matching
│  - CORS Handling
│  - Load Balancing
└──────┬──────────┘
       │ Service Discovery
       │ (via Eureka)
       ▼
┌─────────────────┐
│ Service Registry│
│  (Port 8761)    │
│                 │
│  - Service Lookup
│  - Health Checks
└──────┬──────────┘
       │
       ├─────────────┬──────────────┬──────────────┬──────────────┐
       │             │              │              │              │
       ▼             ▼              ▼              ▼              ▼
┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐
│  Auth    │  │ Product  │  │   Cart   │  │  Order   │  │  (Future)│
│ Service  │  │ Service  │  │ Service  │  │ Service  │  │ Services │
│  :9001   │  │  :9002   │  │  :8083   │  │  :8084   │  │          │
└────┬─────┘  └────┬─────┘  └────┬─────┘  └────┬─────┘  └────┬─────┘
     │             │              │              │              │
     ▼             ▼              ▼              ▼              ▼
┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐
│  auth_db │  │product_db│  │  cart_db │  │ order_db │  │          │
└──────────┘  └──────────┘  └──────────┘  └──────────┘  └──────────┘
```

### **Authentication Flow**

```
1. User Login Request
   Angular → POST /auth/authenticate → API Gateway → Auth Service

2. Authentication
   Auth Service validates credentials → Generates JWT Token

3. Response
   Auth Service → API Gateway → Angular
   Response includes: { userId, role } + JWT in Authorization header

4. Subsequent Requests
   Angular stores JWT → Includes in Authorization: Bearer <token>
   API Gateway can validate token → Forward to respective microservice

5. Service-to-Service Communication
   Services can communicate via Eureka service discovery
   Load balancing handled automatically
```

---

## 📡 Endpoints

### **Auth Service Endpoints**
Base URL: `http://localhost:9005/auth` (via Gateway)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/auth/authenticate` | User login - Returns JWT token and user info |
| POST | `/auth/sign-up` | User registration - Creates new user account |

---

### **Product Service Endpoints**
Base URL: `http://localhost:9005/product` (via Gateway)

#### Public Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/product` | Get all products |
| GET | `/product/{id}` | Get product by ID |
| GET | `/product/search/{title}` | Search products by title |
| GET | `/product/category/{id}` | Get products by category ID |

#### Admin Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/product/admin` | Create new product (multipart/form-data) |
| PUT | `/product/admin/{id}` | Update product (multipart/form-data) |
| DELETE | `/product/admin/{id}` | Delete product |
| POST | `/product/admin/category` | Create category |
| GET | `/product/admin/category` | Get all categories |

---

### **Cart Service Endpoints**
Base URL: `http://localhost:9005/api/customer` (via Gateway)

#### Customer Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/customer/cart` | Add item to cart |
| POST | `/api/customer/addition` | Increase item quantity |
| POST | `/api/customer/deduction` | Decrease item quantity |
| GET | `/api/customer/cart/{userId}` | Get user's cart |
| GET | `/api/customer/coupon/{userId}/{code}` | Apply coupon to cart |
| DELETE | `/api/customer/cart/{userId}` | Clear cart (used in checkout) |

#### Admin Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/admin/coupons` | Create coupon |
| GET | `/api/admin/coupons` | Get all coupons |

---

### **Order Service Endpoints**
Base URL: `http://localhost:9005/api` (via Gateway)

#### Customer Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/customer/placedOrder` | Place new order |
| GET | `/api/customer/myOrders/{userId}` | Get user's order history |
| GET | `/api/customer/ordered-products/{orderId}` | Get ordered products details |

#### Admin Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/admin/placedOrders` | Get all orders |
| PUT | `/api/admin/order/{orderId}/{status}` | Update order status |
| GET | `/api/admin/order/analytics` | Get order analytics by status |

---

## 🚀 How to Run the Project

### **Prerequisites**
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Node.js 16+ and npm
- Angular CLI 16+

### **Database Setup**
1. Create MySQL databases:
   ```sql
   CREATE DATABASE auth_db;
   CREATE DATABASE product_db;
   CREATE DATABASE cart_db;
   CREATE DATABASE order_db;
   ```

2. Update database credentials in each service's `application.properties`:
   - `spring.datasource.username`
   - `spring.datasource.password`

### **Backend Services (Run in Order)**

#### 1. Start Service Registry (Eureka Server)
```bash
cd Backend/service-registry
mvn spring-boot:run
```
**Port:** 8761  
**Dashboard:** http://localhost:8761

#### 2. Start API Gateway
```bash
cd Backend/api-gateway
mvn spring-boot:run
```
**Port:** 9005

#### 3. Start Microservices (Can run in parallel)

**Auth Service:**
```bash
cd Backend/auth-service
mvn spring-boot:run
```
**Port:** 9001

**Product Service:**
```bash
cd Backend/product-service
mvn spring-boot:run
```
**Port:** 9002

**Cart Service:**
```bash
cd Backend/cart-service
mvn spring-boot:run
```
**Port:** 8083

**Order Service:**
```bash
cd Backend/order-service
mvn spring-boot:run
```
**Port:** 8084

### **Frontend**

```bash
cd Frontend
npm install
ng serve
```
**Port:** 4200  
**URL:** http://localhost:4200

### **Verify Services**
- Eureka Dashboard: http://localhost:8761 (Check all services are registered)
- API Gateway: http://localhost:9005
- Frontend: http://localhost:4200

---

## ⚙️ Environment Variables

### **Service Registry** (`application.properties`)
```properties
server.port=8761
spring.application.name=service-registry
eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false
```

### **API Gateway** (`application.yml`)
```yaml
server:
  port: 9005
spring:
  application:
    name: api-gateway
eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
```

### **Microservices** (Example: Auth Service)
```properties
server.port=9001
spring.application.name=AUTH-SERVICE
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/

spring.datasource.url=jdbc:mysql://localhost:3306/auth_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Note:** Similar configuration for other services with respective database names and ports.

---

## ✨ Features

### **Authentication & Authorization**
- ✅ User Registration (Sign Up)
- ✅ User Login with JWT Token
- ✅ Role-based Access Control (Admin/Customer)
- ✅ Secure token-based authentication

### **Product Management**
- ✅ Product CRUD Operations (Admin)
- ✅ Product Search and Filtering
- ✅ Category Management
- ✅ Product Image Upload
- ✅ Public Product Browsing

### **Shopping Cart**
- ✅ Add/Remove Products from Cart
- ✅ Update Item Quantities
- ✅ Apply Coupon Codes
- ✅ Cart Persistence
- ✅ Coupon Management (Admin)

### **Order Management**
- ✅ Place Orders
- ✅ View Order History (Customer)
- ✅ Order Status Tracking
- ✅ Admin Order Management
- ✅ Order Status Updates (Admin)
- ✅ Order Analytics Dashboard

### **Admin Panel**
- ✅ Product Management Dashboard
- ✅ Order Management
- ✅ Category Management
- ✅ Coupon Management
- ✅ Order Analytics

### **Customer Features**
- ✅ Product Browsing
- ✅ Product Search
- ✅ Shopping Cart
- ✅ Order Placement
- ✅ Order History
- ✅ View Order Details

---

## 🚧 Future Enhancements

- **Payment Integration**: Integrate payment gateways (Stripe, PayPal)
- **Notification Service**: Email/SMS notifications for order updates
- **Inventory Service**: Separate service for inventory management
- **Review & Rating Service**: Product reviews and ratings
- **Recommendation Service**: AI-based product recommendations
- **Image Service**: Dedicated service for image storage and processing
- **API Rate Limiting**: Implement rate limiting in API Gateway
- **Distributed Tracing**: Add Zipkin/Jaeger for request tracing
- **Config Server**: Centralized configuration management
- **Message Queue**: RabbitMQ/Kafka for async communication
- **Docker & Kubernetes**: Containerization and orchestration
- **CI/CD Pipeline**: Automated deployment pipeline
- **Monitoring & Logging**: ELK Stack or Prometheus + Grafana
- **Caching**: Redis for caching frequently accessed data
- **Search Service**: Elasticsearch for advanced product search

---

## 📝 License

This project is for educational purposes.

---

## 👨‍💻 Author

E-Commerce Microservices Project

---

**Happy Coding! 🚀**
