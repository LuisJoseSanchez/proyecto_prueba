# Aplicación de prueba

Curso de Herramientas IA para programación en Java.

IES El Rincón
Las Palmas de Gran Canaria

## 🚀 Quick Start

### Prerequisites
- **Java 21+** (LTS)
- **Maven 3.9.6+** (included in project)
- Windows 11 or compatible OS

### Run Locally

```powershell
# Add Maven to PATH (first time only)
$env:PATH += ";.\maven\apache-maven-3.9.6\bin"

# Start the application
mvn spring-boot:run
```

Application will be available at: **http://localhost:8080**

## 📋 Project Info

| Property | Value |
|----------|-------|
| **Group ID** | com.example |
| **Artifact ID** | demo |
| **Version** | 0.0.1-SNAPSHOT |
| **Java Version** | 21 |
| **Spring Boot** | 3.2.0 |
| **Build Tool** | Maven 3.9.6 |

## 📡 Available Endpoints

### Welcome
- **GET** `http://localhost:8080/` 
  - Returns welcome message with Java 21 confirmation

### Health & Status
- **GET** `http://localhost:8080/actuator/health`
  - Full application health status with system details
  - Shows Java version, uptime, and component status

- **GET** `http://localhost:8080/api/status`
  - Application status information
  - Timestamp and Java version included

### Information Endpoints
- **GET** `http://localhost:8080/api/info`
  - Application metadata (name, version, description)
  - Java runtime and OS information

### Connectivity
- **POST** `http://localhost:8080/api/ping`
  - Simple ping check with timestamp response

## 🛠️ Build & Package

```powershell
# Clean build
mvn clean package

# Run the packaged JAR
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## 📊 Project Structure

```
proyecto_prueba/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java      (Main Spring Boot app + home endpoint)
│   │   │   ├── api/
│   │   │   │   └── ApiController.java    (Status, Info, Ping endpoints)
│   │   │   └── health/
│   │   │       └── ApplicationHealthIndicator.java  (Custom health checks)
│   │   └── resources/
│   │       └── application.properties    (Actuator config)
│   └── test/
├── pom.xml                              (Maven configuration)
├── README.md                            (This file)
└── target/                              (Build output)
```

## 🔧 Configuration

### Actuator Endpoints
Configured in `src/main/resources/application.properties`:
```properties
management.endpoints.web.exposure.include=health,info
management.endpoint.health.show-details=always
management.endpoint.health.show-components=always
```

## 🔄 Java Upgrade Details

This project was successfully upgraded from **Java 17 to Java 21**:

| Component | Before | After |
|-----------|--------|-------|
| Java Version | 17 | 21 |
| Spring Boot | 3.2.0 | 3.2.0 ✅ |
| Maven | (manual install) | 3.9.6 ✅ |

All dependencies are compatible with Java 21 LTS.

## 📝 Testing the API

### PowerShell Examples

```powershell
# GET requests
Invoke-WebRequest -Uri http://localhost:8080/actuator/health
Invoke-WebRequest -Uri http://localhost:8080/api/status
Invoke-WebRequest -Uri http://localhost:8080/api/info

# POST request
Invoke-WebRequest -Uri http://localhost:8080/api/ping -Method POST
```

### Using curl (if installed)
```powershell
curl http://localhost:8080/api/status
curl -X POST http://localhost:8080/api/ping
```

## 📦 Dependencies

- **spring-boot-starter-web**: REST API and embedded Tomcat
- **spring-boot-starter-actuator**: Health checks and metrics
- **spring-boot-starter-parent**: 3.2.0 (dependency management)

## 🐛 Troubleshooting

### Port 8080 Already in Use
```powershell
# Stop existing Java process
Get-Process java | Stop-Process -Force

# Or configure a different port
$env:SERVER_PORT=8081
mvn spring-boot:run
```

### Maven Not Found
```powershell
# Add Maven to PATH
$env:PATH += ";.\maven\apache-maven-3.9.6\bin"
mvn -v
```

## 📄 License

Open source project for demonstration purposes.

---

**Last Updated**: March 2, 2026  
**Java Runtime**: 25.0.2 LTS (compatible with 21+ requirement)  
**Ready for Production**: With additional configuration
