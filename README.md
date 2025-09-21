# Spring Boot Logging & Monitoring

## 📖 Overview
Demonstrates structured logging with SLF4J + Logback, environment-based log levels, and rolling file configuration.

## 🏗️ Project Structure
src/main/java/com/example/logging
├── LoggingApplication.java
├── controller/LogController.java
└── service/DemoService.java
resources
├── application.properties
├── application-prod.properties
└── logback-spring.xml


## ⚡ Key Concepts
- SLF4J abstraction with Logback implementation
- `logging.level` & environment-specific configs
- File logging & rolling policies

## ▶️ Run Locally
```bash
mvn spring-boot:run

Visit: http://localhost:8080/log/test