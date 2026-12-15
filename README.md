# AI Recruitment Platform 🚀

An AI-powered recruitment management platform built using **Java, Spring Boot, Spring Security, Spring AI, PostgreSQL, and Docker**.

The platform helps companies manage recruitment workflows by connecting **Admins, Recruiters, and Candidates** through secure REST APIs with AI-powered resume analysis and interview assistance.

---

# 🔗 Project Links

🚀 **Live API**

https://ai-recruitment-platform-4utj.onrender.com

📘 **Swagger API Documentation**

https://ai-recruitment-platform-4utj.onrender.com/swagger-ui/index.html

💻 **GitHub Repository**

https://github.com/saicharan838/ai-recruitment-platform

---

# 📌 Project Overview

The AI Recruitment Platform is a backend-focused recruitment management system designed to simplify hiring workflows.

The application provides:

- Secure authentication and authorization
- Company and job management
- Candidate recruitment workflow
- Resume upload and analysis
- AI-based resume-job matching
- AI interview question generation
- AI interview answer evaluation

The backend is developed using Spring Boot following a layered architecture and deployed using Docker on Render with PostgreSQL database hosting.

---

# ✨ Features

## 🔐 Authentication & Authorization

- JWT-based authentication
- Role-based access control
- Secure API endpoints
- Multiple user roles:
  - ADMIN
  - RECRUITER
  - CANDIDATE

---

# 👨‍💼 Admin Features

- Manage companies
- Manage users
- Control recruitment platform access
- Maintain system-level operations

---

# 👔 Recruiter Features

Recruiters can:

- Create and manage companies
- Create job postings
- Define job requirements
- View candidate applications
- Schedule interviews
- Evaluate candidate performance

---

# 👨‍🎓 Candidate Features

Candidates can:

- Register and login securely
- Upload resumes
- Apply for jobs
- Track application status
- Participate in AI-assisted interviews

---

# 🤖 AI Features

## Resume Processing

- Resume upload functionality
- Resume text extraction
- Resume skill analysis

## Resume-Job Matching

The system analyzes:

- Candidate skills
- Job requirements
- Technology alignment

and generates a compatibility score.

## AI Interview Assistant

Implemented AI capabilities for:

- Interview question generation
- Candidate answer evaluation
- Performance feedback generation

AI integration is implemented using local LLM execution with Ollama and Spring AI.

---

# 🛠 Tech Stack

## Backend

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Security | Authentication & Authorization |
| JWT | Secure API Authentication |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| Maven | Dependency Management |

---

## Database

### Development

- MySQL

### Production

- PostgreSQL (Neon)

---

## AI Integration

| Technology | Purpose |
|---|---|
| Spring AI | AI Integration Framework |
| Ollama | Local LLM Execution |

---

## Deployment & Tools

| Tool | Usage |
|---|---|
| Docker | Containerization |
| Render | Cloud Deployment |
| Git/GitHub | Version Control |
| Postman | API Testing |
| Swagger/OpenAPI | API Documentation |
| IntelliJ IDEA | Development Environment |

---

# 🏗 System Architecture

```
Client
  |
  |
Swagger / Postman
  |
  |
Spring Boot REST API
  |
  |-------------------------------
  |              |                |
Security     Services        AI Layer
 JWT         Business        Spring AI
             Logic           Ollama
  |
Repository Layer
  |
PostgreSQL Database
  |
Render Cloud
```

---

# 📂 Project Structure

```
src/main/java

com.saicharan.ai_recruitment_platform

├── controller
├── service
├── repository
├── entity
├── dto
├── security
└── config
```

---

# 🔐 Security Architecture

The application uses Spring Security with JWT authentication.

Authentication Flow:

```
User Login
    |
    ↓
Validate Credentials
    |
    ↓
Generate JWT Token
    |
    ↓
Access Protected APIs
```

---

# 🗄 Database Design

Main entities:

```
User
 |
 |---- Candidate
 |
 |---- Recruiter

Company
 |
Job
 |
Application
 |
Resume
 |
Interview
```

Relationships:

- One company can have multiple jobs
- Candidates can apply for multiple jobs
- Applications connect candidates and jobs
- Resumes are linked with candidates
- Interviews are associated with applications

---

# 📘 API Documentation

Swagger UI provides interactive API documentation.

Available APIs include:

## Authentication

- User Login
- JWT Token Generation

## Company APIs

- Create Company
- Manage Companies

## Job APIs

- Create Jobs
- Fetch Jobs
- Manage Job Details

## Application APIs

- Apply for Jobs
- Track Applications

## Resume APIs

- Upload Resume
- Resume Analysis

## AI APIs

- Resume Matching
- Interview Generation
- Interview Evaluation

---

# 🚀 Deployment

The application is deployed using Docker on Render.

Deployment Architecture:

```
GitHub Repository
        |
        ↓
Docker Build
        |
        ↓
Render Deployment
        |
        ↓
Spring Boot Application
        |
        ↓
PostgreSQL Database
```

Production Components:

- Backend: Spring Boot
- Containerization: Docker
- Hosting: Render
- Database: Neon PostgreSQL

---

# ⚙️ Local Setup

## Prerequisites

Install:

- Java 17+
- Maven
- MySQL
- Ollama (for AI features)

---

## Clone Repository

```bash
git clone https://github.com/saicharan838/ai-recruitment-platform.git
```

---

## Configure Database

Update database details in:

```
src/main/resources/application.properties
```

---

## Run Application

Using Maven:

```bash
mvn spring-boot:run
```

Application runs on:

```
http://localhost:8080
```

---

# 📸 Screenshots

## Swagger API Documentation

![Swagger Overview](README-assets/swagger-overview.png)

## JWT Authentication

![JWT Login](README-assets/jwt-login.png)

## Job Management API

![Job API](README-assets/job-api.png)

## AI Resume Matching

![Resume Matching](README-assets/resume-matching.png)

## Live Deployment

![Deployment Success](README-assets/deployment-success.png)

---

# 🔮 Future Improvements

Planned enhancements:

- React frontend application
- Candidate and recruiter dashboards
- Email notifications
- Advanced RAG-based resume search
- Analytics dashboard
- Automated interview scheduling

---

# 👨‍💻 Author

**Sai Charan Naragani**

B.Tech Computer Science Engineering

GitHub:

https://github.com/saicharan838

LinkedIn:

https://www.linkedin.com/in/sai-charan-42b2b429b/

---

⭐ If you find this project interesting, feel free to explore the APIs through Swagger documentation.# AI Recruitment Platform 🚀

An AI-powered recruitment management platform built using **Java, Spring Boot, Spring Security, Spring AI, PostgreSQL, and Docker**.

The platform helps companies manage recruitment workflows by connecting **Admins, Recruiters, and Candidates** through secure REST APIs with AI-powered resume analysis and interview assistance.

---

# 🔗 Project Links

🚀 **Live API**

https://ai-recruitment-platform-4utj.onrender.com

📘 **Swagger API Documentation**

https://ai-recruitment-platform-4utj.onrender.com/swagger-ui/index.html

💻 **GitHub Repository**

https://github.com/saicharan838/ai-recruitment-platform

---

# 📌 Project Overview

The AI Recruitment Platform is a backend-focused recruitment management system designed to simplify hiring workflows.

The application provides:

- Secure authentication and authorization
- Company and job management
- Candidate recruitment workflow
- Resume upload and analysis
- AI-based resume-job matching
- AI interview question generation
- AI interview answer evaluation

The backend is developed using Spring Boot following a layered architecture and deployed using Docker on Render with PostgreSQL database hosting.

---

# ✨ Features

## 🔐 Authentication & Authorization

- JWT-based authentication
- Role-based access control
- Secure API endpoints
- Multiple user roles:
  - ADMIN
  - RECRUITER
  - CANDIDATE

---

# 👨‍💼 Admin Features

- Manage companies
- Manage users
- Control recruitment platform access
- Maintain system-level operations

---

# 👔 Recruiter Features

Recruiters can:

- Create and manage companies
- Create job postings
- Define job requirements
- View candidate applications
- Schedule interviews
- Evaluate candidate performance

---

# 👨‍🎓 Candidate Features

Candidates can:

- Register and login securely
- Upload resumes
- Apply for jobs
- Track application status
- Participate in AI-assisted interviews

---

# 🤖 AI Features

## Resume Processing

- Resume upload functionality
- Resume text extraction
- Resume skill analysis

## Resume-Job Matching

The system analyzes:

- Candidate skills
- Job requirements
- Technology alignment

and generates a compatibility score.

## AI Interview Assistant

Implemented AI capabilities for:

- Interview question generation
- Candidate answer evaluation
- Performance feedback generation

AI integration is implemented using local LLM execution with Ollama and Spring AI.

---

# 🛠 Tech Stack

## Backend

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Security | Authentication & Authorization |
| JWT | Secure API Authentication |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| Maven | Dependency Management |

---

## Database

### Development

- MySQL

### Production

- PostgreSQL (Neon)

---

## AI Integration

| Technology | Purpose |
|---|---|
| Spring AI | AI Integration Framework |
| Ollama | Local LLM Execution |

---

## Deployment & Tools

| Tool | Usage |
|---|---|
| Docker | Containerization |
| Render | Cloud Deployment |
| Git/GitHub | Version Control |
| Postman | API Testing |
| Swagger/OpenAPI | API Documentation |
| IntelliJ IDEA | Development Environment |

---

# 🏗 System Architecture

```
Client
  |
  |
Swagger / Postman
  |
  |
Spring Boot REST API
  |
  |-------------------------------
  |              |                |
Security     Services        AI Layer
 JWT         Business        Spring AI
             Logic           Ollama
  |
Repository Layer
  |
PostgreSQL Database
  |
Render Cloud
```

---

# 📂 Project Structure

```
src/main/java

com.saicharan.ai_recruitment_platform

├── controller
├── service
├── repository
├── entity
├── dto
├── security
└── config
```

---

# 🔐 Security Architecture

The application uses Spring Security with JWT authentication.

Authentication Flow:

```
User Login
    |
    ↓
Validate Credentials
    |
    ↓
Generate JWT Token
    |
    ↓
Access Protected APIs
```

---

# 🗄 Database Design

Main entities:

```
User
 |
 |---- Candidate
 |
 |---- Recruiter

Company
 |
Job
 |
Application
 |
Resume
 |
Interview
```

Relationships:

- One company can have multiple jobs
- Candidates can apply for multiple jobs
- Applications connect candidates and jobs
- Resumes are linked with candidates
- Interviews are associated with applications

---

# 📘 API Documentation

Swagger UI provides interactive API documentation.

Available APIs include:

## Authentication

- User Login
- JWT Token Generation

## Company APIs

- Create Company
- Manage Companies

## Job APIs

- Create Jobs
- Fetch Jobs
- Manage Job Details

## Application APIs

- Apply for Jobs
- Track Applications

## Resume APIs

- Upload Resume
- Resume Analysis

## AI APIs

- Resume Matching
- Interview Generation
- Interview Evaluation

---

# 🚀 Deployment

The application is deployed using Docker on Render.

Deployment Architecture:

```
GitHub Repository
        |
        ↓
Docker Build
        |
        ↓
Render Deployment
        |
        ↓
Spring Boot Application
        |
        ↓
PostgreSQL Database
```

Production Components:

- Backend: Spring Boot
- Containerization: Docker
- Hosting: Render
- Database: Neon PostgreSQL

---

# ⚙️ Local Setup

## Prerequisites

Install:

- Java 17+
- Maven
- MySQL
- Ollama (for AI features)

---

## Clone Repository

```bash
git clone https://github.com/saicharan838/ai-recruitment-platform.git
```

---

## Configure Database

Update database details in:

```
src/main/resources/application.properties
```

---

## Run Application

Using Maven:

```bash
mvn spring-boot:run
```

Application runs on:

```
http://localhost:8080
```

---

# 📸 Screenshots

## Swagger API Documentation

![Swagger Overview](README-assets/swagger-overview.png)

## JWT Authentication

![JWT Login](README-assets/jwt-login.png)

## Job Management API

![Job API](README-assets/job-api.png)

## AI Resume Matching

![Resume Matching](README-assets/resume-matching.png)

## Live Deployment

![Deployment Success](README-assets/deployment-success.png)

---

# 🔮 Future Improvements

Planned enhancements:

- React frontend application
- Candidate and recruiter dashboards
- Email notifications
- Advanced RAG-based resume search
- Analytics dashboard
- Automated interview scheduling

---

# 👨‍💻 Author

**Sai Charan Naragani**

B.Tech Computer Science Engineering

GitHub:

https://github.com/saicharan838

LinkedIn:

https://www.linkedin.com/in/sai-charan-42b2b429b/

---

⭐ If you find this project interesting, feel free to explore the APIs through Swagger documentation.