# AI Recruitment Platform

An AI-powered recruitment management system built using Java and Spring Boot.

This platform helps recruiters manage companies, jobs, candidates, applications, resume analysis, and AI-based interview evaluation.

## Features

### Authentication & Authorization
- JWT based authentication
- Role based access control
- Supports Admin, Recruiter, and Candidate roles

### Recruiter Features
- Create and manage companies
- Create job postings
- View candidate applications
- Schedule interviews

### Candidate Features
- Upload resume
- Apply for jobs
- Participate in interviews

### AI Features
- Resume parsing
- Resume-job matching
- AI generated interview questions
- AI answer evaluation

## Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate

### Database
- MySQL

### AI Integration
- Ollama Local LLM
- Spring AI

### Tools
- Maven
- Git
- Postman
- IntelliJ IDEA

## Project Structure

```
src/main/java
|
├── controller
├── service
├── repository
├── entity
├── dto
├── security
└── config
```

## How to Run

### Prerequisites
- Java 17+
- Maven
- MySQL
- Ollama (for AI features)

### Steps

1. Clone the repository

```
git clone https://github.com/saicharan838/ai-recruitment-platform.git
```

2. Configure database details in `application.properties`

3. Run the application

```
mvn spring-boot:run
```

## Demo Accounts

### Admin

```
Email: admin@airecruitment.com
Password: Admin@123
```

### Recruiter

```
Email: recruiter@gmail.com
Password: Recruiter@123
```

### Candidate

```
Email: testcandidate@gmail.com
Password: Candidate@123
```

## Future Improvements

- Frontend integration
- Cloud deployment
- Advanced RAG based resume search
- Email notifications