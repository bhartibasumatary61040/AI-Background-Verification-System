# AI Background Verification System

A Spring Boot based AI-inspired Background Verification System that performs multiple verification checks in parallel using a Multi-Agent Architecture. The project demonstrates asynchronous processing, in-memory caching, REST APIs, and smart report generation.

## Features

- Multi-Agent Architecture
- Identity Verification Agent
- Criminal Verification Agent
- Financial Verification Agent
- Address Verification Agent
- Parallel Processing using CompletableFuture
- In-Memory Cache
- RESTful APIs
- Smart Verification Report
- Feedback Processing
- Modular and Scalable Design

## Tech Stack

- Java 17
- Spring Boot
- Maven
- REST API
- CompletableFuture
- ConcurrentHashMap (Cache)
- IntelliJ IDEA
- Postman
- Git & GitHub

## Project Structure

```
src
 ├── agent
 │     ├── IdentityAgent
 │     ├── CriminalAgent
 │     ├── FinancialAgent
 │     ├── AddressAgent
 │     └── VerificationAgent
 │
 ├── cache
 │     └── CacheManager
 │
 ├── controller
 │     └── VerificationController
 │
 ├── model
 │     ├── VerificationResult
 │     ├── SmartReport
 │     └── FeedbackRequest
 │
 ├── service
 │     └── VerificationService
 │
 └── BackgroundVerificationApplication
```

## REST APIs

### Verify All

```
GET /verify
```

Runs all verification agents in parallel.

---

### Submit Feedback

```
POST /feedback
```

Example Request

```json
{
  "feedback": "Address verification required"
}
```

---

### Smart Report

```
GET /report
```

Returns a consolidated verification report.

## Project Workflow

```
Client Request
      │
      ▼
Verification Controller
      │
      ▼
Verification Service
      │
      ├── Identity Agent
      ├── Criminal Agent
      ├── Financial Agent
      └── Address Agent
      │
      ▼
Parallel Execution (CompletableFuture)
      │
      ▼
Cache Manager
      │
      ▼
Smart Report
```

## Sample Output

- Identity Verification ✔
- Criminal Verification ✔
- Financial Verification ✔
- Address Verification ✔

## Future Enhancements

- Database Integration (MySQL)
- JWT Authentication
- Docker Support
- Swagger/OpenAPI
- Email Notification
- Unit Testing with JUnit & Mockito

## Author

**Bharati Basumatary**

QA Automation Engineer

- Java
- Spring Boot
- REST APIs
- Selenium
- Playwright
- API Testing
