# Agents Instructions

## Product Overview
- Simple REST API demo built with Spring Boot that exposes health, status and information endpoints.
- Includes a `rockets` CRUD API backed by in-memory storage and a static Angular frontend.

## Technical Implementation

### Tech Stack
- Language: **Java 21+**
- Framework: **Spring Boot 3.2.0**
- Database: **in-memory (List)**
- Security: **none (no auth)**
- Testing: **JUnit via Maven default**
- Logging: **Spring Boot logging (Logback)**

### Development workflow
```bash
# Set up the project
# add maven to PATH: $env:PATH += ";.\maven\apache-maven-3.9.6\bin"
# Build/Compile the project
mvn clean package
# Run the project
mvn spring-boot:run
# Test the project
mvn test
# Deploy the project
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

### Folder structure
```text
.                         # Project root  
├── AGENTS.md             # This file with instructions for AI agents
├── README.md             # The main human documentation file
├── pom.xml               # Maven configuration
├── specs/                # API specification docs
├── src/                  # source code
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java
│   │   │   ├── api/            # status/info/ping controllers
│   │   │   ├── rockets/        # rocket CRUD controllers/services
│   │   │   └── health/         # custom health indicator
│   │   └── resources/         # static frontend, properties
│   └── test/
└── target/                 # build output
``` 

## Environment
- Code and documentation must be in English.
- Chat responses must be in the language of the user prompt.
- Sacrifice grammar for conciseness in responses.
- This is a windows environment using git bash terminal. 
- My default branch is `main`.
