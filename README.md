# 🎬 VidTube – YouTube-Inspired Backend REST API

VidTube is a  backend REST API inspired by YouTube, built using **Java & Spring Boot 4**.  
It supports secure JWT authentication, video upload & streaming via AWS S3, channel subscriptions, playlists, and email verification.

Designed with clean architecture principles and scalable backend patterns.

---

## 🚀 Features

### 🔐 Authentication & Security
- JWT-based Authentication
- OAuth2 Resource Server
- Role-based Authorization
- Email Verification (via Resend)
- Secure password handling
- Request validation

### 🎥 Video Management
- Video upload to AWS S3
- Pre-signed URL generation
- Secure video streaming
- Video metadata management
- Playlist support

### 📺 Channel & Subscription System
- Channel creation & management
- Subscribe / Unsubscribe functionality
- Subscription tracking
- User roles

### 📂 Playlist Support
- Create playlists
- Add/remove videos
- Playlist-video mapping

### 📊 Production-Ready Features
- Spring Boot Actuator
- Dockerized PostgreSQL
- Clean layered architecture
- DTO pattern
- Utility-based modular design
- JPA/Hibernate ORM

---

## 🛠 Tech Stack

| Layer      | Technology                     |
| ---------- | ------------------------------ |
| Language   | Java 25                        |
| Framework  | Spring Boot 4                  |
| Security   | Spring Security + JWT + OAuth2 |
| Database   | PostgreSQL                     |
| ORM        | Spring Data JPA (Hibernate)    |
| Storage    | AWS S3                         |
| Email      | Resend                         |
| Build Tool | Maven                          |
| DevOps     | Docker                         |

---

## 📁 Project Structure

```
src/main/java/com/youtube
│
├── auth/                # Authentication logic
├── configuration/       # App, JWT, Security, S3 configs
├── controllers/         # REST Controllers
├── dtos/                # Request/Response DTOs
├── entities/            # JPA Entities
├── repositories/        # JPA Repositories
├── services/            # Business Logic Layer
├── utils/               # Utility classes
│
└── YoutubeBackendApplication.java
```

---

## 🗄 Database Configuration (Docker)

```yaml
services:
  postgres:
    image: postgres:latest
    environment:
      POSTGRES_DB: youtube_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: your_passoword
    ports:
      - "5432:5432"
```

Run:

```bash
docker compose up -d
```

---

## ⚙️ Environment Variables

Configure inside `application.yml` or as environment variables:

```
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/youtube_db
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=your_passoword

JWT_SECRET=your-secret-key

AWS_ACCESS_KEY_ID=your-key
AWS_SECRET_ACCESS_KEY=your-secret
AWS_REGION=your-region

RESEND_API_KEY=your-resend-key
```

---

## 🔑 Authentication Flow

1. User registers  
2. Email verification is sent  
3. User logs in  
4. JWT token is generated  
5. Token must be sent in request header:

```
Authorization: Bearer <jwt-token>
```

---

## 📡 Example API Endpoints

### Auth
```
POST   /api/auth/register
POST   /api/auth/login
POST   /api/auth/verify
```

### Videos
```
POST   /api/videos
GET    /api/videos/{id}
GET    /api/videos
DELETE /api/videos/{id}
```

### Subscriptions
```
POST   /api/subscriptions/{channelId}
DELETE /api/subscriptions/{channelId}
```

### Playlists
```
POST   /api/playlists
POST   /api/playlists/{playlistId}/videos
GET    /api/playlists/{id}
```

---

## 🧪 Running the Application

Build:

```bash
mvn clean install
```

Run:

```bash
mvn spring-boot:run
```

Or:

```bash
./mvnw spring-boot:run
```

---

## 🏗 Architecture Overview

- **Controller Layer** → Handles HTTP requests  
- **Service Layer** → Business logic  
- **Repository Layer** → Database interaction  
- **DTO Layer** → Data transfer abstraction  
- **Utility Layer** → Reusable helpers (JWT, S3, Email)  

Follows Clean Layered Architecture principles.

---

## 📈 Future Improvements

- Video chunk upload
- Video transcoding pipeline
- Caching with Redis
- Like/Comment system
- Search with Elasticsearch
- Rate limiting
- Microservices architecture

---


```
