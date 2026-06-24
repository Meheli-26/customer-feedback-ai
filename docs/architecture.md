# System Architecture

## 1. Overview

The AI-Powered Customer Feedback Intelligence Platform is designed using a microservice-friendly architecture consisting of:

* React Frontend
* Spring Boot Backend
* MongoDB Database
* Python FastAPI AI Service

The system collects customer feedback, processes it through AI models, stores analysis results, and provides dashboards and chatbot capabilities.

---

## 2. High-Level Architecture

+----------------------+
|      React UI        |
+----------+-----------+
           |
           |
           v
+----------------------+
|   Spring Boot API    |
| Authentication       |
| Feedback Management  |
| Dashboard APIs       |
+----------+-----------+
           |
    +------+------+
    |             |
    v             v
+---------+   +-------------+
| MongoDB |   | AI Service  |
+---------+   | FastAPI     |
              +------+------+
                     |
                     v
             +---------------+
             | NLP Models    |
             | Transformers  |
             +---------------+
```

---

## 3. Component Responsibilities

### Frontend (React)

Responsibilities:

* User Login
* Dashboard Display
* Feedback Upload
* Chat Interface
* Report Visualization

The frontend communicates only with Spring Boot APIs.

---

### Backend (Spring Boot)

Responsibilities:

* Authentication and Authorization
* Feedback Management
* Dashboard APIs
* AI Service Integration
* Business Logic
* Data Validation

The backend acts as the central orchestrator.

---

### Database (MongoDB)

Stores:

#### Users Collection

```json
{
  "_id": "",
  "name": "",
  "email": "",
  "password": "",
  "role": ""
}
```

#### Feedback Collection

```json
{
  "_id": "",
  "customerId": "",
  "feedbackText": "",
  "source": "",
  "createdAt": ""
}
```

#### Analysis Results Collection

```json
{
  "_id": "",
  "feedbackId": "",
  "sentiment": "",
  "category": "",
  "confidence": 0.95
}
```

---

### AI Service (FastAPI)

Responsibilities:

* Sentiment Analysis
* Topic Classification
* AI Summary Generation
* Chatbot Responses

Keeping AI separate allows model updates without redeploying the backend.

---

## 4. Request Flow

### Feedback Analysis Flow

1. User uploads feedback.
2. Spring Boot stores feedback in MongoDB.
3. Spring Boot sends feedback text to AI Service.
4. AI Service performs sentiment analysis.
5. AI Service returns prediction.
6. Backend stores analysis result.
7. Frontend displays insights.

---

## 5. Security Architecture

### Authentication

* JWT Token Based Authentication

### Authorization

Roles:

* ADMIN
* ANALYST

### Password Storage

* BCrypt Password Hashing

### API Protection

All APIs except login and registration require authentication.

---

## 6. API Design

### Authentication APIs

```http
POST /api/v1/auth/register
POST /api/v1/auth/login
```

### Feedback APIs

```http
POST /api/v1/feedback
GET /api/v1/feedback
POST /api/v1/feedback/upload
```

### Dashboard APIs

```http
GET /api/v1/dashboard/summary
GET /api/v1/dashboard/trends
```

### Chat APIs

```http
POST /api/v1/chat
```

---

## 7. Database Index Strategy

### Users

Unique Index:

```text
email
```

### Feedback

Indexes:

```text
createdAt
source
sentiment
```

These indexes improve filtering and dashboard performance.

---

## 8. Logging Strategy

Log Levels:

### INFO

* User Login
* Feedback Upload
* Analysis Completed

### WARN

* Invalid Requests
* Missing Data

### ERROR

* Database Failure
* AI Service Failure
* Authentication Errors

Sensitive information such as passwords and JWT tokens must never be logged.

---

## 9. Deployment Architecture

Components will be containerized using Docker.

Deployment Targets:

* Azure App Service
* Azure VM
* Docker Containers

Future deployment may include Kubernetes support.

---

## 10. Architecture Decisions

| Decision            | Reason                          |
| ------------------- | ------------------------------- |
| Spring Boot         | Enterprise-grade backend        |
| MongoDB             | Flexible document storage       |
| FastAPI             | Lightweight AI service          |
| JWT                 | Stateless authentication        |
| React               | Modern UI framework             |
| Docker              | Consistent deployment           |
| Microservice Design | Scalability and maintainability |
