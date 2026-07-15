# 🛡️ Secure API Threat Detection Platform

[![Java](https://img.shields.io/badge/Java-17-orange)](https://www.java.com)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)](https://www.mysql.com)
[![JWT](https://img.shields.io/badge/Auth-JWT-red)](https://jwt.io)
[![License](https://img.shields.io/badge/License-MIT-yellow)](LICENSE)

A **secure REST API** built with Spring Boot that allows authenticated users to report suspicious API activities. Features JWT-based authentication, role-based access control, and a clean MVC architecture.

---

## 📌 Project Overview

This project simulates a real-world API threat monitoring system. Organizations expose APIs that can be targeted by attackers (SQL injection, brute force, DDoS, etc.). This platform allows security-aware users to **report suspicious activities** they observe, and administrators to **monitor and manage** those reports.

> **Why is it called "Threat Detection"?**  
> The platform detects threats by collecting crowd-sourced reports from authenticated users. Each report contains a suspicious URL, description, and severity level — enabling security teams to track and respond to API threats.

---

## ✨ Features

| Feature | Description |
|--------|-------------|
| 🔐 **JWT Authentication** | Stateless token-based authentication |
| 👤 **User Registration** | New users can create accounts |
| 🔑 **User Login** | Returns JWT token on successful login |
| 📝 **Submit Reports** | Authenticated users submit threat reports |
| 📋 **View My Reports** | Users see only their own reports |
| 🛠️ **Admin Dashboard** | Admins view ALL reports from all users |
| 🗑️ **Delete Reports** | Admins can remove false positives |
| ✅ **Input Validation** | All inputs validated before saving |
| ⚠️ **Global Error Handling** | Clean JSON error responses |
| 🔒 **Password Hashing** | BCrypt hashing — no plain text passwords |

---

## 🏗️ Architecture

```
MVC Architecture (Model - View - Controller)
                                    
┌─────────────────────────────────────────────────────────────────┐
│                        HTTP REQUEST                             │
└─────────────────────────┬───────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────┐
│              SPRING SECURITY FILTER CHAIN                       │
│  JwtAuthenticationFilter → validates JWT → sets SecurityContext │
└─────────────────────────┬───────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────┐
│                     CONTROLLER LAYER                            │
│   AuthController | ThreatReportController | AdminController     │
└─────────────────────────┬───────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────┐
│                      SERVICE LAYER                              │
│           AuthService | ThreatReportService                     │
└─────────────────────────┬───────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────┐
│                    REPOSITORY LAYER                             │
│         UserRepository | ThreatReportRepository                 │
└─────────────────────────┬───────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────┐
│                    MySQL DATABASE                               │
│              users | threat_reports                             │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🔐 Authentication Flow

```
CLIENT                          SERVER
  │                               │
  │  POST /auth/login             │
  │  {username, password}         │
  │──────────────────────────────►│
  │                               │  1. JwtFilter runs (no token yet)
  │                               │  2. AuthController.login()
  │                               │  3. AuthManager.authenticate()
  │                               │  4. UserDetailsService.loadByUsername()
  │                               │  5. BCrypt.matches(raw, hashed)
  │                               │  6. JwtUtil.generateToken()
  │  200 OK                       │
  │  {token: "eyJhbGci..."}       │
  │◄──────────────────────────────│
  │                               │
  │  GET /reports                 │
  │  Authorization: Bearer <JWT>  │
  │──────────────────────────────►│
  │                               │  1. JwtFilter extracts token
  │                               │  2. JwtUtil.validateToken()
  │                               │  3. Set authentication in SecurityContext
  │                               │  4. Controller gets @AuthenticationPrincipal
  │                               │  5. Service fetches reports from DB
  │  200 OK                       │
  │  [{id:1, title:"..."}]        │
  │◄──────────────────────────────│
```

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|-----------|---------|---------|
| Java | 17 | Programming Language |
| Spring Boot | 3.2.0 | Framework |
| Spring Security | (with Boot) | Authentication & Authorization |
| Spring Data JPA | (with Boot) | Database ORM |
| MySQL | 8.0+ | Database |
| JJWT | 0.11.5 | JWT Token Library |
| Lombok | Latest | Reduce Boilerplate Code |
| Bean Validation | (with Boot) | Input Validation |
| Maven | 3.9+ | Build Tool |

---

## 📁 Folder Structure

```
src/main/java/com/securethreat/
│
├── ThreatDetectionApplication.java       ← Entry point (@SpringBootApplication)
│
├── config/
│   └── SecurityConfig.java               ← Spring Security configuration
│
├── controller/
│   ├── AuthController.java               ← /auth/register, /auth/login
│   ├── ThreatReportController.java       ← /reports (GET, POST)
│   └── AdminController.java              ← /admin/reports (GET, DELETE)
│
├── dto/                                  ← Data Transfer Objects
│   ├── RegisterRequest.java              ← Registration input DTO
│   ├── LoginRequest.java                 ← Login input DTO
│   ├── AuthResponse.java                 ← Auth response (token) DTO
│   ├── ThreatReportRequest.java          ← Report submission DTO
│   └── ThreatReportResponse.java         ← Report response DTO
│
├── entity/                               ← JPA Entities (DB Tables)
│   ├── User.java                         ← users table
│   └── ThreatReport.java                 ← threat_reports table
│
├── exception/                            ← Custom Exceptions
│   ├── BadRequestException.java          ← 400 errors
│   ├── ResourceNotFoundException.java    ← 404 errors
│   └── GlobalExceptionHandler.java       ← Handles all exceptions
│
├── repository/                           ← Spring Data JPA Repositories
│   ├── UserRepository.java
│   └── ThreatReportRepository.java
│
├── security/                             ← Security components
│   ├── CustomUserDetailsService.java     ← Loads user from DB for Spring Security
│   └── JwtAuthenticationFilter.java      ← Validates JWT on every request
│
├── service/                              ← Business Logic
│   ├── AuthService.java                  ← Registration & Login logic
│   └── ThreatReportService.java          ← Report CRUD logic
│
└── util/
    └── JwtUtil.java                      ← JWT generation & validation
```

---

## 🗄️ Database Schema

```sql
-- Table: users
CREATE TABLE users (
    id          BIGINT      AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50) NOT NULL UNIQUE,
    email       VARCHAR(100) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,          -- BCrypt hashed
    role        VARCHAR(20) NOT NULL,           -- ROLE_USER or ROLE_ADMIN
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: threat_reports
CREATE TABLE threat_reports (
    id              BIGINT      AUTO_INCREMENT PRIMARY KEY,
    title           VARCHAR(100) NOT NULL,
    description     TEXT NOT NULL,
    suspicious_url  VARCHAR(255),
    severity        VARCHAR(20) NOT NULL,       -- LOW, MEDIUM, HIGH
    reported_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    user_id         BIGINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```

---

## 📡 API Endpoints

| Method | Endpoint | Auth Required | Role | Description |
|--------|----------|---------------|------|-------------|
| POST | `/auth/register` | ❌ No | Any | Register new user |
| POST | `/auth/login` | ❌ No | Any | Login and get JWT token |
| GET | `/reports` | ✅ Yes | USER/ADMIN | Get my reports |
| POST | `/reports` | ✅ Yes | USER/ADMIN | Submit new report |
| GET | `/admin/reports` | ✅ Yes | ADMIN only | Get all reports |
| DELETE | `/admin/reports/{id}` | ✅ Yes | ADMIN only | Delete a report |

---

## 🚀 How to Run Locally

### Prerequisites
- Java 17+
- MySQL 8.0+
- Maven 3.9+

### Steps

1. **Clone the repository**
```bash
git clone https://github.com/yourusername/threat-detection-api.git
cd threat-detection-api
```

2. **Setup MySQL database**
```bash
mysql -u root -p < src/main/resources/schema.sql
```

3. **Configure application.properties**
```properties
# Update these with your MySQL credentials:
spring.datasource.username=root
spring.datasource.password=yourpassword
```

4. **Run the application**
```bash
mvn spring-boot:run
```

5. **Test the API** using the Postman collection (`postman_collection.json`)

App runs at: `http://localhost:8080`

### Default Admin Credentials
```
Username: admin
Password: admin123
```

---

## 📸 Screenshots

> *Add screenshots of Postman requests here after running the project*

---

## 🔮 Future Improvements

- [ ] Rate limiting per user (prevent spam reports)
- [ ] Email notifications for high-severity reports
- [ ] Pagination for report lists
- [ ] Report status tracking (Open, Investigating, Resolved)
- [ ] Dashboard with threat statistics
- [ ] Swagger/OpenAPI documentation
- [ ] Unit tests with JUnit 5 + Mockito

---

## 👨‍💻 Author

**Your Name** — Java Backend Developer

[![GitHub](https://img.shields.io/badge/GitHub-yourusername-black)](https://github.com/yourusername)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-yourprofile-blue)](https://linkedin.com/in/yourprofile)

---

## 📄 License

This project is licensed under the MIT License.
