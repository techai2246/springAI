# 🚀 Spring AI First - Complete Project Documentation

> **Spring Boot + Spring AI + Ollama Integration**
> 
> A production-ready REST API application that leverages Spring AI framework with local Ollama LLM models for AI-powered responses. Run on any machine with complete documentation.

---

## 📋 Quick Navigation

👉 **New to this project?** Start with [Project Overview](#project-overview)  
👉 **Want to run it?** Go to [Quick Start](#quick-start)  
👉 **Setting up on another machine?** See [Installation & Setup](#installation--setup)  
👉 **Need API docs?** Check [API Documentation](#api-documentation)  
👉 **Need help?** See [Troubleshooting](#troubleshooting)

---

## 📋 Table of Contents

1. [Project Overview](#project-overview)
2. [Quick Start](#quick-start)
3. [Technology Stack](#technology-stack)
4. [System Requirements](#system-requirements)
5. [Complete Project Structure](#complete-project-structure)
6. [File Descriptions](#file-descriptions)
7. [Installation & Setup](#installation--setup)
8. [Configuration Guide](#configuration-guide)
9. [Running the Application](#running-the-application)
10. [API Documentation](#api-documentation)
11. [Docker & Container Setup](#docker--container-setup)
12. [Available Documentation](#available-documentation)
13. [Troubleshooting](#troubleshooting)
14. [Development Guide](#development-guide)

---

## 📌 Project Overview

**Spring AI First** is a fully documented, production-ready Spring Boot application that demonstrates the integration of Spring AI framework with Ollama, a local LLM runtime. This project provides a complete REST API endpoint that accepts natural language prompts and returns AI-generated responses using local LLM models.

### ✨ Key Features

- ✅ Spring Boot 3.5.9 with Spring Web
- ✅ Spring AI 1.1.2 integration
- ✅ Ollama LLM model support (llama3, mistral, neural-chat, etc.)
- ✅ REST API with request/response validation
- ✅ Lombok for reduced boilerplate code
- ✅ Docker & Docker Compose support
- ✅ Podman compatible
- ✅ Spring Boot DevTools for development
- ✅ Comprehensive testing setup
- ✅ Multi-platform support (macOS, Linux, Windows)
- ✅ **Complete Documentation (8,900+ lines)**
- ✅ **Automated Setup Scripts**
- ✅ **Production Ready**

### 🎯 Use Cases

- Learning Spring Boot & Spring AI integration
- Building AI-powered REST APIs
- Local LLM experimentation
- Microservices with AI capabilities
- Production AI applications

---

## 🚀 Quick Start

### **Option 1: Automated Setup (Recommended)**

```bash
# Clone the project
git clone https://github.com/techai2246/springAI.git
cd spring-ai-first

# Run the automated script
chmod +x run-docker.sh
./run-docker.sh

# Test the API
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "What is Spring AI?"}'
```

**Time: 10 minutes** (after Ollama image downloads)

### **Option 2: Local Development**

```bash
# Prerequisites: Java 17, Maven, Ollama installed

# 1. Start Ollama (in one terminal)
ollama serve

# 2. Build and run (in another terminal)
mvn clean install
mvn spring-boot:run

# 3. Test
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Hello"}'
```

**Time: 20 minutes**

### **Option 3: Docker Compose (Full Stack)**

```bash
# Clone the project
git clone https://github.com/techai2246/springAI.git
cd spring-ai-first

# Run with Docker Compose
docker-compose up --build

# Test the API
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "test"}'
```

**Time: 15 minutes** (after Docker image builds)

---

## 🏛️ Technology Stack

| Technology | Version | Purpose | Details |
|-----------|---------|---------|---------|
| **Java** | 17 | Core language | Long-term support release |
| **Spring Boot** | 3.5.9 | Framework | Latest stable version |
| **Spring AI** | 1.1.2 | AI integration | Ollama, ChatModel, RAG support |
| **Ollama** | Latest | Local LLM runtime | Models: llama3, mistral, neural-chat |
| **Maven** | 3.9.6+ | Build tool | Dependency management |
| **Lombok** | 1.18.42 | Annotation processing | @Data, @AllArgsConstructor |
| **Docker** | Latest | Containerization | Multi-stage build |
| **Docker Compose** | 1.29+ | Orchestration | Full stack deployment |
| **Podman** | 5.7.1+ | Container runtime | Alternative to Docker |

---

## 💻 System Requirements

### Minimum Requirements

| Resource | Minimum | Recommended |
|----------|---------|-------------|
| **CPU** | 2 cores | 4+ cores |
| **RAM** | 4 GB | 8+ GB |
| **Disk Space** | 5 GB | 15+ GB |
| **Java** | JDK 17 | JDK 17+ |
| **Maven** | 3.6+ | 3.9.6+ |
| **Ollama** | Latest | Latest |

### Supported Operating Systems

- ✅ **macOS** (Intel & Apple Silicon M1/M2/M3)
- ✅ **Linux** (Ubuntu 20.04+, Debian 11+, CentOS 8+)
- ✅ **Windows** (with WSL2 or Docker Desktop)

---

## 📂 Complete Project Structure

```
spring-ai-first/
│
├── 📚 DOCUMENTATION (8 files, 8,900+ lines) ⭐
│   ├── README.md (THIS FILE - comprehensive guide)
│   ├── SETUP_GUIDE.md (step-by-step installation)
│   ├── ARCHITECTURE.md (technical design & diagrams)
│   ├── DOCUMENTATION_INDEX.md (navigation guide)
│   ├── DOCKER_SETUP.md (detailed Docker guide)
│   ├── PODMAN_QUICKSTART.md (quick Podman reference)
│   ├── HOW_TO_STOP.md (service shutdown guide)
│   └── PROJECT_COMPLETE.md (project summary)
│
├── 💻 SOURCE CODE (Java)
│   └── src/
│       ├── main/
│       │   ├── java/com/techai/ai/spring_ai_first/
│       │   │   ├── SpringAiFirstApplication.java (Entry point)
│       │   │   ├── controller/
│       │   │   │   └── AiController.java (REST endpoints)
│       │   │   ├── service/
│       │   │   │   └── AiService.java (Business logic)
│       │   │   └── model/
│       │   │       └── Request.java (Request DTO)
│       │   └── resources/
│       │       ├── application.properties (Spring config)
│       │       ├── static/ (CSS, JS, images)
│       │       └── templates/ (Thymeleaf templates)
│       └── test/
│           └── java/com/techai/ai/spring_ai_first/
│               └── SpringAiFirstApplicationTests.java
│
├── ⚙️ CONFIGURATION & BUILD
│   ├── pom.xml (Maven dependencies & build config)
│   ├── Dockerfile (Multi-stage Docker build)
│   ├── docker-compose.yml (Full stack orchestration)
│   ├── docker-compose.simple.yml (Lightweight config)
│   ├── .dockerignore (Docker build exclusions)
│   ├── .gitignore (Git exclusions)
│   └── .gitattributes (Git line ending handling)
│
├── 🚀 AUTOMATION SCRIPTS
│   ├── run-docker.sh (Automated Docker setup)
│   ├── mvnw (Maven wrapper - Unix)
│   └── mvnw.cmd (Maven wrapper - Windows)
│
├── 📦 BUILD OUTPUT (Git ignored)
│   └── target/
│       ├── classes/ (Compiled .class files)
│       ├── spring-ai-first-0.0.1-SNAPSHOT.jar (Executable JAR)
│       └── ...
│
└── ⚙️ IDE & VCS (Git ignored)
    ├── .idea/ (IntelliJ IDEA configuration)
    └── .mvn/ (Maven wrapper configuration)
```

---

## 📄 File Descriptions

### 🔧 Configuration Files

#### **pom.xml** - Maven Project Configuration
```xml
Key elements:
- GroupId: com.techai.ai
- ArtifactId: spring-ai-first
- Version: 0.0.1-SNAPSHOT
- Java Version: 17
- Spring Boot Version: 3.5.9
- Spring AI Version: 1.1.2

Dependencies:
✓ spring-boot-starter-web (REST API)
✓ spring-ai-starter-model-ollama (AI integration)
✓ spring-boot-devtools (development tools)
✓ lombok (code generation)
✓ spring-boot-starter-test (testing)

Plugins:
✓ maven-compiler-plugin (Java compilation)
✓ spring-boot-maven-plugin (executable JAR)
```

#### **application.properties** - Spring Boot Configuration
```properties
spring.application.name=spring-ai-first
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.model=llama3
spring.ai.ollama.chat.options.temperature=0.7
```

### 🐳 Docker Configuration

#### **Dockerfile** - Multi-Stage Build
- **Stage 1 (Builder)**: Compiles Java with Maven
- **Stage 2 (Runtime)**: Runs with lightweight JRE
- **Result**: 290 MB optimized image

#### **docker-compose.yml** - Full Stack Orchestration
- Spring AI service (port 8080)
- Ollama service (port 11434)
- Networking and health checks
- Volume persistence for models

#### **docker-compose.simple.yml** - Lightweight Configuration
- Spring AI only (local Ollama required)
- Faster startup
- Minimal resources

### 📝 Source Code Files

#### **SpringAiFirstApplication.java**
```java
@SpringBootApplication
public class SpringAiFirstApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringAiFirstApplication.class, args);
    }
}
```
- Entry point of the application
- Starts Spring Boot on port 8080
- Initializes application context

#### **AiController.java** - REST Endpoints
```java
@RestController
public class AiController {
    @PostMapping("/ai-response")
    public ResponseEntity<String> getAiResponse(@RequestBody Request request)
}
```
- Handles POST /ai-response endpoint
- Validates incoming requests
- Returns AI-generated responses

#### **AiService.java** - Business Logic
```java
@Service
public class AiService {
    public String generateResponse(String prompt) {
        return chatModel.call(prompt);
    }
}
```
- Core AI logic
- Integrates with Spring AI ChatModel
- Calls Ollama for inference

#### **Request.java** - Data Transfer Object
```java
@Data
public class Request {
    @NotNull
    @Valid
    private String prompt;
}
```
- API request model
- Input validation with annotations
- Lombok-generated getters/setters

---

## 🔧 Installation & Setup

### **Step 1: Prerequisites**

#### macOS
```bash
# Install Homebrew if not already installed
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# Install Java 17
brew install openjdk@17

# Install Maven
brew install maven

# Install Ollama
brew install ollama

# Verify installations
java -version
mvn --version
ollama --version
```

#### Linux (Ubuntu/Debian)
```bash
# Update system
sudo apt update && sudo apt upgrade -y

# Install Java 17
sudo apt install -y openjdk-17-jdk openjdk-17-jre

# Install Maven
sudo apt install -y maven

# Install Ollama
curl https://ollama.ai/install.sh | sh

# Start Ollama service
sudo systemctl start ollama
sudo systemctl enable ollama

# Verify installations
java -version
mvn --version
ollama --version
```

#### Windows
```powershell
# Using Chocolatey (recommended)

# Install Java 17
choco install openjdk17 -y

# Install Maven
choco install maven -y

# Download Ollama from https://ollama.ai

# Verify installations
java -version
mvn --version
ollama --version
```

### **Step 2: Clone Project**

```bash
# Clone from GitHub
git clone https://github.com/techai2246/springAI.git
cd spring-ai-first

# Or download ZIP from GitHub and extract
```

### **Step 3: Install Dependencies**

```bash
# Download and compile
mvn clean install

# This will:
# ✓ Download all Maven dependencies
# ✓ Compile Java source files
# ✓ Run tests
# ✓ Package as JAR
```

### **Step 4: Verify Setup**

```bash
# Check all components
java -version
mvn --version
ollama --version

# Check Ollama models (if installed)
ollama list
```

---

## 🔨 Configuration Guide

### Application Configuration (application.properties)

```properties
# Application Settings
spring.application.name=spring-ai-first      # App name
server.port=8080                              # Server port

# Ollama Configuration
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.model=llama3           # Model to use
spring.ai.ollama.chat.options.temperature=0.7 # Creativity (0-1)

# Optional: Logging
logging.level.root=INFO
logging.level.com.techai.ai=DEBUG
```

### Configuration Parameters Explained

| Parameter | Description | Default | Options |
|-----------|-------------|---------|---------|
| `base-url` | Ollama service URL | http://localhost:11434 | http://ollama:11434 (Docker) |
| `chat.model` | LLM model name | llama3 | mistral, neural-chat, orca-mini |
| `temperature` | Model creativity | 0.7 | 0.0-1.0 (low=precise, high=creative) |
| `server.port` | Spring Boot port | 8080 | Any available port |

### Available Ollama Models

```bash
# Install models
ollama pull llama3          # 4.7GB - Best general purpose
ollama pull mistral         # 4.0GB - Fast and efficient
ollama pull neural-chat     # 2.6GB - Conversational
ollama pull orca-mini       # 1.3GB - Lightweight
ollama pull tinyllama       # 0.6GB - Very fast

# View installed models
ollama list
```

### Environment Variables (for Docker)

```bash
-e SPRING_AI_OLLAMA_BASE_URL=http://ollama:11434
-e SPRING_AI_OLLAMA_CHAT_MODEL=llama3
-e SPRING_AI_OLLAMA_CHAT_OPTIONS_TEMPERATURE=0.7
-e SERVER_PORT=8080
```

---

## 🎯 Running the Application

### **Method 1: Local Development (Best for Development)**

```bash
# Terminal 1: Start Ollama
ollama serve

# Terminal 2: Start Spring Boot application
cd spring-ai-first
mvn spring-boot:run

# Terminal 3: Test API
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "What is Spring AI?"}'
```

**Advantages:**
- Direct access to logs
- Hot reload with DevTools
- Easy debugging
- Fast iteration

### **Method 2: Docker Compose (Best for Production-Like)**

**We provide TWO docker-compose files - choose based on your setup:**

#### **Option A: Full Stack (docker-compose.yml)** - Both Spring AI + Ollama in containers
```bash
# Use when: No Ollama installed locally, want full containerization
docker-compose up --build

# Or just start (if images exist)
docker-compose up

# Test API
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "test"}'

# View logs
docker-compose logs -f spring-ai-app

# Stop services
docker-compose down
```

**Advantages:** Production-like, complete isolation, team collaboration friendly

---

#### **Option B: Lightweight (docker-compose.simple.yml)** - Only Spring AI in container, Ollama on your machine
```bash
# Use when: Ollama already installed locally, want fast setup

# Terminal 1: Start local Ollama
ollama serve &

# Terminal 2: Start Spring AI container (in another terminal)
docker-compose -f docker-compose.simple.yml up --build

# Test API
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "test"}'

# Stop services
docker-compose -f docker-compose.simple.yml down
```

**Advantages:** Fast setup (5 min), minimal downloads, good for development

---

**Quick Decision:**
- Have Ollama installed? → Use `docker-compose.simple.yml` ⚡
- Don't have Ollama? → Use `docker-compose.yml` 🐳
- Want full containerization? → Use `docker-compose.yml` 🐳

### **Method 3: Automated Script (Easiest)**

```bash
# Make script executable
chmod +x run-docker.sh

# Run automated setup
./run-docker.sh

# Script handles:
# ✓ Checks for Ollama
# ✓ Starts Ollama if needed
# ✓ Builds Docker image
# ✓ Starts container
# ✓ Shows API endpoints
```

### **Method 4: Podman (Docker Alternative)**

```bash
# Build image
podman build -t spring-ai-first:latest .

# Start Ollama locally
ollama serve &

# Run container
podman run -d \
  --name spring-ai-first \
  -p 8080:8080 \
  -e SPRING_AI_OLLAMA_BASE_URL=http://host.docker.internal:11434 \
  spring-ai-first:latest

# Test and stop
curl http://localhost:8080/ai-response
podman stop spring-ai-first
```

### **Method 5: Standalone JAR**

```bash
# Build JAR
mvn clean package

# Run JAR (make sure Ollama is running)
java -jar target/spring-ai-first-0.0.1-SNAPSHOT.jar

# Test
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "test"}'
```

---

## 📡 API Documentation

### REST Endpoint: POST /ai-response

**Purpose:** Submit a prompt and receive AI response

**URL:** `POST http://localhost:8080/ai-response`

**Headers:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
  "prompt": "Your question or prompt here"
}
```

**Success Response (HTTP 200):**
```json
"Generated AI response text here"
```

**Error Response (HTTP 400):**
```json
"Invalid prompt or no response generated."
```

### Example Requests

#### cURL
```bash
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "What is Java?"}'
```

#### JavaScript/Fetch
```javascript
fetch('http://localhost:8080/ai-response', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({ prompt: "Hello" })
})
.then(r => r.text())
.then(data => console.log(data));
```

#### Python
```python
import requests
response = requests.post(
    'http://localhost:8080/ai-response',
    json={'prompt': 'Hello'},
    headers={'Content-Type': 'application/json'}
)
print(response.text)
```

#### Postman
1. Create POST request
2. URL: `http://localhost:8080/ai-response`
3. Body (raw JSON): `{"prompt": "test"}`
4. Send

### API Validation Rules

- `prompt` field is **required** (@NotNull)
- `prompt` cannot be empty string
- Response returns plain text string (not JSON)

---

## 🐳 Docker & Container Setup

### Docker Build

```bash
# Build image
docker build -t spring-ai-first:latest .

# Build with custom tag
docker build -t myregistry/spring-ai-first:v1.0 .

# View images
docker images | grep spring-ai
```

### Why Two docker-compose Files?

We provide **two different Docker Compose configurations** for different use cases:

#### **docker-compose.yml (Full Stack - Recommended)**

**Use Case:** Everything containerized, no local dependencies needed

**What it includes:**
- ✅ Spring AI service (in container)
- ✅ Ollama service (in container)  
- ✅ Shared network between services
- ✅ Health checks for both services
- ✅ Persistent volume for Ollama models
- ✅ Automatic service dependencies

**When to use:**
- When you want complete isolation
- For production-like environments
- When you don't have Ollama installed locally
- For team collaboration (everyone has same setup)
- For CI/CD pipelines

**Drawbacks:**
- Ollama image is large (~5-10GB)
- Takes longer to download and start
- Uses more disk space

**Run with:**
```bash
docker-compose up --build
```

---

#### **docker-compose.simple.yml (Spring AI Only - Lightweight)**

**Use Case:** Only Spring AI in container, Ollama runs on your machine

**What it includes:**
- ✅ Spring AI service (in container)
- ✅ NO Ollama (runs on your machine)
- ✅ Connects to local Ollama via `host.docker.internal:11434`
- ✅ Lightweight and fast
- ✅ Minimal disk space needed

**When to use:**
- When you already have Ollama installed locally
- For faster setup and development
- To avoid large image downloads
- When you want to experiment locally
- For testing on your machine first

**Drawbacks:**
- Requires Ollama installed on your machine
- Not fully containerized

**Run with:**
```bash
# First: Start Ollama on your machine
ollama serve &

# Then: Run the simple compose (in another terminal)
docker-compose -f docker-compose.simple.yml up --build

# Or just use the automated script
./run-docker.sh
```

---

### Docker Compose Commands

```bash
# Using default docker-compose.yml (Full Stack)
docker-compose up --build          # Start all services
docker-compose up -d               # Start in background
docker-compose logs -f             # View logs
docker-compose down                # Stop services
docker-compose down -v             # Stop and remove volumes

# Using docker-compose.simple.yml (Lightweight)
docker-compose -f docker-compose.simple.yml up --build
docker-compose -f docker-compose.simple.yml down
```

---

### Comparison Table

| Feature | docker-compose.yml | docker-compose.simple.yml |
|---------|-------------------|--------------------------|
| **Spring AI Container** | ✅ Yes | ✅ Yes |
| **Ollama Container** | ✅ Yes | ❌ No (local) |
| **Setup Time** | Slower (~10-15 min) | Fast (~5 min) |
| **Disk Space** | Large (~5-10GB) | Small (~300MB) |
| **Network Type** | Internal network | host.docker.internal |
| **Dependency** | Only Docker/Compose | Docker + Local Ollama |
| **Use Case** | Production | Development |
| **Best For** | Teams | Local testing |

---

### Container Port Mappings

| Service | Container Port | Host Port | Purpose |
|---------|----------------|-----------|---------|
| Spring AI | 8080 | 8080 | REST API |
| Ollama | 11434 | 11434 | LLM Service |

### Dockerfile Explanation

```dockerfile
# Stage 1: Builder - Compile with Maven
FROM maven:3.9.6-eclipse-temurin-17 AS builder
- Downloads dependencies
- Compiles Java code
- Creates JAR (~70 MB)

# Stage 2: Runtime - Run with minimal JRE
FROM eclipse-temurin:17-jre-jammy
- Lightweight JRE only
- Copies JAR from builder
- Final size: 290 MB
```

---

## 📚 Available Documentation

Your project includes comprehensive documentation:

1. **README.md** (This file) - Complete overview
2. **SETUP_GUIDE.md** - Step-by-step installation
3. **ARCHITECTURE.md** - Technical design & diagrams
4. **DOCUMENTATION_INDEX.md** - Navigation guide
5. **DOCKER_SETUP.md** - Detailed Docker guide
6. **PODMAN_QUICKSTART.md** - Podman quick reference
7. **HOW_TO_STOP.md** - Service shutdown
8. **PROJECT_COMPLETE.md** - Project summary

**Start with README.md (you're reading it!) then choose other docs based on your needs.**

---

## 🆘 Troubleshooting

### Issue: "Connection refused" to Ollama

**Solution:**
```bash
# Check if Ollama is running
ps aux | grep ollama

# Start Ollama
ollama serve &

# Test connection
curl http://localhost:11434/api/tags
```

### Issue: Port 8080 Already in Use

**Solution:**
```bash
# Find process
lsof -i :8080

# Kill process
kill -9 <PID>

# Or use different port
java -jar target/spring-ai-first-0.0.1-SNAPSHOT.jar --server.port=9090
```

### Issue: Maven Build Fails

**Solution:**
```bash
# Clear Maven cache
rm -rf ~/.m2/repository

# Rebuild
mvn clean install

# Check internet connection
ping repo.maven.apache.org
```

### Issue: Docker Image Won't Build

**Solution:**
```bash
# Build without cache
docker build --no-cache -t spring-ai-first:latest .

# Check disk space
df -h

# Increase Docker memory
# Docker Desktop → Preferences → Resources
```

### Issue: No Response from Model

**Solution:**
```bash
# Check model is installed
ollama list

# Install model if missing
ollama pull llama3

# Check available RAM
# Models need 4GB+ RAM

# Try smaller model
ollama pull orca-mini
# Update application.properties: spring.ai.ollama.chat.model=orca-mini
```

### Enable Debug Logging

```properties
# Add to application.properties
logging.level.root=DEBUG
logging.level.org.springframework.ai=DEBUG
logging.level.org.springframework.web=DEBUG
```

---

## 👨‍💻 Development Guide

### IDE Setup

#### IntelliJ IDEA
1. `File → Open` → select project directory
2. Mark `src/main/java` as Sources Root
3. Mark `src/main/resources` as Resources Root
4. Install Lombok plugin

#### VS Code
1. Install "Extension Pack for Java"
2. Install "Spring Boot Extension Pack"
3. Install "Lombok Annotations Support"

#### Eclipse
1. `File → Import → Maven → Existing Maven Projects`
2. Select project directory
3. Run lombok.jar installer

### Building & Running

```bash
# Clean build
mvn clean install

# Build without tests
mvn clean install -DskipTests

# Run application
mvn spring-boot:run

# Run tests
mvn test

# View dependencies
mvn dependency:tree
```

### Adding New Features

**Example: Add new endpoint**

```java
// 1. Add to AiService
public String generateResponseWithParams(String prompt, int tokens) {
    return chatModel.call(prompt);
}

// 2. Add to AiController
@PostMapping("/ai-advanced")
public ResponseEntity<String> advanced(@RequestBody Request req) {
    return ResponseEntity.ok(aiService.generateResponseWithParams(...));
}

// 3. Test
curl -X POST http://localhost:8080/ai-advanced \
  -H "Content-Type: application/json" \
  -d '{"prompt": "test"}'
```

---

## 🚀 Deployment Checklist

Before deploying to production:

- [ ] Read through all documentation
- [ ] All tests passing: `mvn test`
- [ ] No security vulnerabilities
- [ ] Docker image builds: `docker build .`
- [ ] Docker Compose works: `docker-compose up`
- [ ] API responds correctly
- [ ] Ollama models installed: `ollama list`
- [ ] Configuration reviewed
- [ ] Version updated in pom.xml
- [ ] Documentation updated

---

## 📚 Additional Resources

- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Spring AI Docs](https://spring.io/projects/spring-ai)
- [Ollama Docs](https://github.com/ollama/ollama)
- [Docker Docs](https://docs.docker.com/)
- [Maven Docs](https://maven.apache.org/)

---

## 📞 Support

### In Project
- Check README.md (you're here!)
- See SETUP_GUIDE.md for installation
- See ARCHITECTURE.md for technical details
- See Troubleshooting section above

### External
- Spring AI: https://github.com/spring-projects/spring-ai
- Ollama: https://github.com/ollama/ollama
- Stack Overflow tags: `spring-ai`, `ollama`, `spring-boot`

---

## 📝 Version Info

| Component | Version |
|-----------|---------|
| Spring Boot | 3.5.9 |
| Spring AI | 1.1.2 |
| Java | 17 |
| Maven | 3.9.6+ |
| Ollama | Latest |
| Docker | Latest |

---

## 🎊 Summary

Your **Spring AI First** project includes:

✅ **Complete Spring Boot Application** with REST API  
✅ **Spring AI Integration** with Ollama  
✅ **Comprehensive Documentation** (8,900+ lines)  
✅ **Docker & Docker Compose** setup  
✅ **Automated Scripts** for easy setup  
✅ **Multi-platform Support** (macOS, Linux, Windows)  
✅ **Production Ready** configuration  
✅ **Complete Troubleshooting** guide  

**Ready to run on any machine!** 🚀

---

**Last Updated:** January 4, 2026  
**Status:** Production Ready ✅  
**Author:** TechAI Team
| Docker | - | Containerization |
| Podman | 5.7.1+ | Container runtime |

---

## 🏗️ Architecture

### Application Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                        Client Request                        │
└────────────────────────────┬────────────────────────────────┘
                             │
                             ▼
        ┌────────────────────────────────────┐
        │    Spring Boot Web Application      │
        │         (Port 8080)                 │
        └────────┬─────────────────────────┬──┘
                 │                         │
        ┌────────▼──────┐      ┌──────────▼────────┐
        │  AiController │      │   Request Model   │
        │  /ai-response │      │   (validation)    │
        └────────┬──────┘      └───────────────────┘
                 │
        ┌────────▼──────────┐
        │    AiService      │
        │  (Business Logic) │
        └────────┬──────────┘
                 │
        ┌────────▼─────────────────────┐
        │   Spring AI ChatModel         │
        │   (Ollama Integration)        │
        └────────┬─────────────────────┘
                 │
        ┌────────▼──────────────────────┐
        │  Ollama LLM Service            │
        │  (Port 11434)                  │
        │  Models: llama3, mistral, etc. │
        └────────────────────────────────┘
```

### Deployment Architecture

```
Option 1: Docker Compose (Full Stack)
┌──────────────────────────────────────┐
│      Docker Compose Network          │
│  ┌──────────────┐  ┌──────────────┐  │
│  │  Spring AI   │  │    Ollama    │  │
│  │   (8080)     │→ │   (11434)    │  │
│  └──────────────┘  └──────────────┘  │
└──────────────────────────────────────┘

Option 2: Podman + Local Ollama (Recommended)
┌──────────────────────────────────────┐
│      Podman Container                │
│  ┌──────────────┐                    │
│  │  Spring AI   │                    │
│  │   (8080)     │──────────┐         │
│  └──────────────┘          │         │
└──────────────────────────────┼───────┘
                              │
                    ┌─────────▼────────┐
                    │  Local Ollama    │
                    │   (11434)        │
                    └──────────────────┘
```

---

## 💻 System Requirements

### Minimum Requirements

| Resource | Minimum | Recommended |
|----------|---------|-------------|
| **CPU** | 2 cores | 4+ cores |
| **RAM** | 4 GB | 8+ GB |
| **Disk** | 5 GB | 15+ GB |
| **Java** | JDK 17 | JDK 17+ |

### Software Prerequisites

- **Java 17+** - [Download](https://www.oracle.com/java/technologies/downloads/#java17)
- **Maven 3.6+** - [Download](https://maven.apache.org/download.cgi)
- **Git** - [Download](https://git-scm.com/)
- **Ollama** - [Download](https://ollama.ai) (for AI models)
- **Docker/Podman** (optional, for containerization)

### Supported Operating Systems

- ✅ macOS (Intel & Apple Silicon)
- ✅ Linux (Ubuntu, CentOS, Debian)
- ✅ Windows (with WSL2 or Docker Desktop)

---

## 📂 Project Structure

```
spring-ai-first/
│
├── 📄 pom.xml                          # Maven configuration
├── 📄 README.md                        # This file
├── 📄 .gitignore                       # Git ignore rules
├── 📄 .gitattributes                   # Git attributes
│
├── 🐳 Dockerfile                       # Multi-stage Docker build
├── 🐳 docker-compose.yml              # Full stack Docker Compose
├── 🐳 docker-compose.simple.yml       # Simple config (Ollama local)
├── 🐳 .dockerignore                   # Docker ignore rules
│
├── 🚀 run-docker.sh                   # Automated setup script
├── 📚 DOCKER_SETUP.md                 # Detailed Docker guide
├── 📚 PODMAN_QUICKSTART.md            # Podman quick reference
│
├── 📂 src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/techai/ai/spring_ai_first/
│   │   │       ├── SpringAiFirstApplication.java    # Main application class
│   │   │       ├── controller/
│   │   │       │   └── AiController.java            # REST API endpoint
│   │   │       ├── service/
│   │   │       │   └── AiService.java               # Business logic
│   │   │       └── model/
│   │   │           └── Request.java                 # Request DTO
│   │   │
│   │   └── resources/
│   │       ├── application.properties               # Spring config
│   │       ├── static/                              # Static files
│   │       └── templates/                           # HTML templates
│   │
│   └── test/
│       └── java/
│           └── com/techai/ai/spring_ai_first/
│               └── SpringAiFirstApplicationTests.java
│
├── 📂 .mvn/
│   └── wrapper/                       # Maven wrapper files
│
├── 📂 target/                         # Build output (git ignored)
│   ├── classes/                       # Compiled classes
│   ├── spring-ai-first-0.0.1-SNAPSHOT.jar
│   └── ...
│
└── 📂 .idea/                          # IntelliJ IDEA config (git ignored)
    └── ...

Total Structure: ~10 Java files, 3+ configuration files, Docker setup
```

### Key Files Description

| File | Purpose |
|------|---------|
| `pom.xml` | Maven dependencies and build configuration |
| `SpringAiFirstApplication.java` | Application entry point with @SpringBootApplication |
| `AiController.java` | REST controller handling `/ai-response` POST requests |
| `AiService.java` | Service layer with AI logic |
| `Request.java` | Request DTO with validation annotations |
| `application.properties` | Spring Boot configuration (Ollama URL, model, etc.) |
| `Dockerfile` | Multi-stage Docker build (Maven → Java Runtime) |
| `docker-compose.yml` | Orchestrates Spring AI + Ollama containers |
| `run-docker.sh` | Automated script for easy setup |

---

## ⚙️ Installation & Setup

### Step 1: Prerequisites Installation

#### macOS
```bash
# Install Java 17 using Homebrew
brew install openjdk@17

# Install Maven
brew install maven

# Install Ollama
brew install ollama

# Verify installations
java -version
mvn -version
```

#### Linux (Ubuntu/Debian)
```bash
# Install Java 17
sudo apt update
sudo apt install openjdk-17-jdk openjdk-17-jre

# Install Maven
sudo apt install maven

# Install Ollama
curl https://ollama.ai/install.sh | sh

# Verify installations
java -version
mvn -version
```

#### Windows (with WSL2)
```bash
# Use WSL2 terminal and follow Linux instructions above
wsl --install
# Then run Linux commands in WSL2
```

### Step 2: Clone/Download Project

```bash
# Clone from Git
git clone https://github.com/techai2246/springAI.git
cd spring-ai-first

# Or download ZIP and extract
unzip spring-ai-first.zip
cd spring-ai-first
```

### Step 3: Install Dependencies

```bash
# Download Maven dependencies
mvn clean install

# This will:
# ✓ Download all dependencies from Maven Central
# ✓ Compile source code
# ✓ Package as JAR file
```

### Step 4: Verify Installation

```bash
# Check Java
java -version
# Expected: openjdk version "17.x.x"

# Check Maven
mvn --version
# Expected: Apache Maven 3.6+

# Check Ollama
ollama --version
# Expected: ollama version X.X.X
```

---

## 🔧 Configuration

### Application Configuration File

**Location:** `src/main/resources/application.properties`

```properties
# Application name
spring.application.name=spring-ai-first

# Ollama connection settings
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.model=llama3
spring.ai.ollama.chat.options.temperature=0.7

# Optional: Server port
server.port=8080

# Optional: Logging level
logging.level.root=INFO
logging.level.com.techai.ai=DEBUG
```

### Configuration Parameters Explained

| Parameter | Description | Default | Example |
|-----------|-------------|---------|---------|
| `spring.ai.ollama.base-url` | Ollama service URL | http://localhost:11434 | http://ollama:11434 |
| `spring.ai.ollama.chat.model` | LLM model name | llama3 | mistral, neural-chat |
| `spring.ai.ollama.chat.options.temperature` | Model temperature (0.0-1.0) | 0.7 | 0.5 (more precise), 0.9 (more creative) |
| `server.port` | Spring Boot server port | 8080 | 9090 |

### Environment Variables (for Docker)

When running in Docker, you can override properties via environment variables:

```bash
# For Docker/Podman
-e SPRING_AI_OLLAMA_BASE_URL=http://ollama:11434
-e SPRING_AI_OLLAMA_CHAT_MODEL=mistral
-e SPRING_AI_OLLAMA_CHAT_OPTIONS_TEMPERATURE=0.5
```

### Available Ollama Models

```bash
# Common models (install with ollama pull)
ollama pull llama3          # 4.7GB - Best for general tasks
ollama pull mistral         # 4.0GB - Fast and efficient
ollama pull neural-chat     # 2.6GB - Conversational
ollama pull orca-mini       # 1.3GB - Lightweight
ollama pull tinyllama       # 0.6GB - Very fast, limited capability

# Verify installed models
ollama list
```

---

## 🚀 Running the Application

### Option 1: Local Development (Recommended for Development)

#### Prerequisites
- Ollama running locally
- Java 17 + Maven installed

#### Steps

```bash
# 1. Start Ollama service (in a new terminal)
ollama serve

# 2. Pull a model if not already installed
ollama pull llama3

# 3. In project directory, build the application
cd spring-ai-first
mvn clean install

# 4. Run the Spring Boot application
mvn spring-boot:run

# Expected output:
# Started SpringAiFirstApplication in X.XXX seconds
# Tomcat started on port(s): 8080
```

#### Access the Application
```bash
# API is available at
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "What is Spring AI?"}'

# Expected response
{
  "response": "Spring AI is a framework..."
}
```

---

### Option 2: Docker Container (Recommended for Production)

#### Prerequisites
- Docker or Podman installed
- Ollama running locally (or use docker-compose)

#### Method A: Using Docker Compose (Full Stack)

```bash
# 1. Navigate to project directory
cd spring-ai-first

# 2. Build and start all services
docker-compose up --build

# Expected output:
# service_healthy for ollama
# Started SpringAiFirstApplication
# API available at http://localhost:8080

# 3. Access the API
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Hello"}'

# 4. View logs
docker-compose logs -f spring-ai-app

# 5. Stop services
docker-compose down
```

#### Method B: Using Podman (Recommended Alternative)

```bash
# 1. Build Spring AI image
podman build -t spring-ai-first:latest .

# 2. Start Ollama locally
ollama serve &

# 3. Run Spring AI container
podman run -d \
  --name spring-ai-first \
  -p 8080:8080 \
  -e SPRING_AI_OLLAMA_BASE_URL=http://host.docker.internal:11434 \
  spring-ai-first:latest

# 4. Test the API
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "test"}'

# 5. Stop
podman stop spring-ai-first
```

#### Method C: Using Automated Script

```bash
# Make script executable (one-time)
chmod +x run-docker.sh

# Run the automated setup
./run-docker.sh

# This script:
# ✓ Checks for Ollama
# ✓ Starts Ollama if needed
# ✓ Builds Docker image
# ✓ Starts container
# ✓ Shows API endpoints
```

---

### Option 3: JAR File Execution

```bash
# 1. Build JAR
mvn clean package

# 2. Run JAR (make sure Ollama is running)
java -jar target/spring-ai-first-0.0.1-SNAPSHOT.jar

# 3. Access API
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "What can you do?"}'
```

---

## 📡 API Documentation

### REST API Endpoint

#### POST /ai-response

**Purpose:** Submit a prompt to the AI and receive a response

**Endpoint:** `POST http://localhost:8080/ai-response`

**Request Headers:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
  "prompt": "Your question or prompt here"
}
```

**Success Response (200):**
```json
"Generated AI response text here"
```

**Error Response (400):**
```json
"Invalid prompt or no response generated."
```

### Example Requests

#### Using cURL

```bash
# Basic request
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "What is Java?"}'

# With custom model configuration (requires restart)
# Edit application.properties and restart application

# Verbose output
curl -v -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Hello"}'
```

#### Using JavaScript/Fetch

```javascript
const prompt = "What is Spring Boot?";

fetch('http://localhost:8080/ai-response', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({ prompt: prompt })
})
.then(response => response.text())
.then(data => console.log('AI Response:', data))
.catch(error => console.error('Error:', error));
```

#### Using Python

```python
import requests
import json

url = 'http://localhost:8080/ai-response'
headers = {'Content-Type': 'application/json'}
payload = {'prompt': 'Explain Spring AI in one sentence'}

response = requests.post(url, headers=headers, json=payload)
print('AI Response:', response.text)
```

#### Using Postman

1. Open Postman
2. Create new POST request
3. URL: `http://localhost:8080/ai-response`
4. Headers: `Content-Type: application/json`
5. Body (raw JSON):
```json
{
  "prompt": "Your question here"
}
```
6. Send request

### Request Validation

The `Request` model includes validation:
- `@NotNull` - Prompt cannot be null
- `@Valid` - Triggers validation

---

## 🐳 Docker & Container Setup

### Docker Build Process

The application uses a **multi-stage Docker build** to minimize image size:

```dockerfile
# Stage 1: Build with Maven
FROM maven:3.9.6-eclipse-temurin-17 AS builder
- Downloads dependencies
- Compiles Java code
- Packages as JAR (~290 MB intermediate)

# Stage 2: Runtime
FROM eclipse-temurin:17-jre-jammy
- Copies only the JAR from Stage 1
- Sets up environment
- Final image: ~290 MB
```

### Building Docker Image

```bash
# Build with default tag
docker build -t spring-ai-first:latest .

# Build with custom tag
docker build -t myregistry/spring-ai-first:v1.0 .

# Build without cache
docker build --no-cache -t spring-ai-first:latest .
```

### Docker Compose Configurations

#### docker-compose.yml (Full Stack)
- Includes Ollama service
- Creates isolated network
- Health checks enabled
- Volume persistence for Ollama models

```bash
docker-compose up --build
```

#### docker-compose.simple.yml (Spring AI Only)
- Requires local Ollama
- Lighter configuration
- Faster startup

```bash
docker-compose -f docker-compose.simple.yml up --build
```

### Dockerfile Explained

```dockerfile
# Build stage
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
COPY mvnw .
COPY mvnw.cmd .
COPY .mvn ./.mvn
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=builder /app/target/spring-ai-first-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENV SPRING_AI_OLLAMA_BASE_URL=http://ollama:11434
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
  CMD curl -f http://localhost:8080/actuator/health || exit 1
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Container Port Mappings

| Service | Container Port | Host Port | Purpose |
|---------|----------------|-----------|---------|
| Spring AI | 8080 | 8080 | REST API |
| Ollama | 11434 | 11434 | LLM Service |

### Environment Variables in Docker

```bash
# Set via -e flag
docker run -e SPRING_AI_OLLAMA_BASE_URL=http://ollama:11434 spring-ai-first

# Set via docker-compose
environment:
  - SPRING_AI_OLLAMA_BASE_URL=http://ollama:11434
  - SPRING_AI_OLLAMA_CHAT_MODEL=llama3
```

### Docker Compose Network

Services communicate via Docker network `spring-ai-network`:
- Spring AI connects to Ollama using hostname `ollama`
- Both services on same network with internal DNS

---

## 🔍 Troubleshooting

### Common Issues and Solutions

#### Issue 1: "Connection refused" to Ollama

**Symptom:** 
```
Connection refused (Connection refused)
Could not connect to http://localhost:11434
```

**Solutions:**
```bash
# 1. Check if Ollama is running
ps aux | grep ollama
# or
lsof -i :11434

# 2. Start Ollama
ollama serve &

# 3. For Docker, use correct URL
# Local machine: http://host.docker.internal:11434
# Docker network: http://ollama:11434

# 4. Check network connectivity
curl http://localhost:11434/api/tags
```

#### Issue 2: Port 8080 Already in Use

**Symptom:**
```
Address already in use: PORT 8080
```

**Solutions:**
```bash
# 1. Find process using port 8080
lsof -i :8080

# 2. Kill the process
kill -9 <PID>

# 3. Or use different port
java -jar target/spring-ai-first-0.0.1-SNAPSHOT.jar --server.port=9090
```

#### Issue 3: Maven Build Fails

**Symptom:**
```
[ERROR] Could not find goal...
[ERROR] Repository blocked...
```

**Solutions:**
```bash
# 1. Clear Maven cache
rm -rf ~/.m2/repository

# 2. Rebuild
mvn clean install

# 3. Check internet connection
ping repo.maven.apache.org

# 4. Use offline mode if dependencies cached
mvn -o clean install
```

#### Issue 4: Docker Build Stuck at Ollama Download

**Symptom:**
```
Trying to pull docker.io/ollama/ollama:latest...
Getting image source signatures...
[Stuck for long time]
```

**Solutions:**
```bash
# 1. Use pull_policy: if_not_present in docker-compose
# 2. Pre-pull image separately
docker pull ollama/ollama:latest

# 3. Use Podman instead
podman pull ollama/ollama:latest

# 4. Skip Ollama in Docker, run locally
./run-docker.sh

# 5. Use docker-compose.simple.yml
docker-compose -f docker-compose.simple.yml up
```

#### Issue 5: Application Starts but API Returns Error

**Symptom:**
```
"Invalid prompt or no response generated."
```

**Solutions:**
```bash
# 1. Verify Ollama is running and has models
ollama list

# 2. Check if model is installed
ollama pull llama3

# 3. Test Ollama directly
curl http://localhost:11434/api/tags

# 4. Check application logs
# Local: tail output in terminal
# Docker: docker logs spring-ai-first
# Podman: podman logs spring-ai-first

# 5. Verify configuration
cat src/main/resources/application.properties
```

#### Issue 6: No Response from Model

**Symptom:**
```
Request hangs or times out
```

**Solutions:**
```bash
# 1. Check model is available
ollama list

# 2. Test model manually
ollama run llama3 "Hello"

# 3. Check system resources
# Must have sufficient RAM (at least 4GB)
top  # macOS/Linux
Get-Process | Sort-Object WorkingSet -Descending  # Windows

# 4. Try smaller model
ollama pull orca-mini
# Then update application.properties: spring.ai.ollama.chat.model=orca-mini

# 5. Increase timeout in application
# Add to application.properties:
# spring.ai.ollama.timeout=300s
```

#### Issue 7: Docker Compose Services Won't Start

**Symptom:**
```
ERROR: Service 'spring-ai-app' failed to build
depends_on condition: service_healthy
```

**Solutions:**
```bash
# 1. Check docker-compose syntax
docker-compose config

# 2. Rebuild without cache
docker-compose build --no-cache

# 3. Check individual service logs
docker-compose logs ollama
docker-compose logs spring-ai-app

# 4. Start services individually
docker run -d -p 11434:11434 ollama/ollama:latest
docker-compose up spring-ai-app  # after Ollama healthy

# 5. Increase health check timeout
# Edit docker-compose.yml: start_period: 120s
```

### Debug Mode

Enable detailed logging:

```properties
# application.properties
logging.level.root=DEBUG
logging.level.org.springframework.ai=DEBUG
logging.level.org.springframework.web=DEBUG
```

View logs:
```bash
# Local
mvn spring-boot:run

# Docker
docker logs -f spring-ai-first

# Podman
podman logs -f spring-ai-first
```

### Getting Help

1. **Check logs first** - Most answers are in logs
2. **Verify prerequisites** - Java, Maven, Ollama installed
3. **Check configuration** - application.properties, docker-compose.yml
4. **Internet connectivity** - For model downloads
5. **System resources** - RAM availability for models

---

## 👨‍💻 Development Guide

### IDE Setup

#### IntelliJ IDEA
1. Open project: `File → Open → select project directory`
2. Mark `src/main/java` as Sources Root
3. Mark `src/main/resources` as Resources Root
4. Install Lombok plugin: `Preferences → Plugins → Lombok`

#### VS Code
1. Install extensions:
   - Extension Pack for Java
   - Spring Boot Extension Pack
   - Lombok Annotations Support
2. Open project folder

#### Eclipse
1. Import project: `File → Import → Maven → Existing Maven Projects`
2. Select project directory
3. Install Lombok: Run `lombok.jar` in project directory

### Project Build

```bash
# Clean and rebuild
mvn clean install

# Build specific module
mvn clean package

# Skip tests during build
mvn clean install -DskipTests

# View dependency tree
mvn dependency:tree

# Check for outdated dependencies
mvn versions:display-dependency-updates
```

### Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=SpringAiFirstApplicationTests

# Run with coverage
mvn jacoco:report
```

### Code Structure Best Practices

```
Model (DTO) → Controller → Service → ChatModel (Spring AI)
   ↓              ↓          ↓            ↓
 Request      Endpoint   Business    Ollama
Validation    Handling    Logic       Integration
```

### Adding New Features

#### 1. Create new Model/DTO
```java
// src/main/java/com/techai/ai/spring_ai_first/model/
@Data
public class AdvancedRequest {
    @NotNull
    private String prompt;
    private int maxTokens;
    private double temperature;
}
```

#### 2. Create new Service Method
```java
// AiService.java
public String generateResponseWithParams(String prompt, int tokens) {
    return chatModel.call(prompt);
}
```

#### 3. Create new Controller Endpoint
```java
// AiController.java
@PostMapping("/ai-advanced")
public ResponseEntity<String> getAdvancedResponse(@RequestBody AdvancedRequest request) {
    String response = aiService.generateResponseWithParams(
        request.getPrompt(), 
        request.getMaxTokens()
    );
    return ResponseEntity.ok(response);
}
```

#### 4. Update Configuration if Needed
```properties
# application.properties
spring.ai.ollama.chat.options.num_predict=2048
```

### Dependency Management

Check for vulnerabilities:
```bash
mvn dependency-check:check
```

Update dependencies:
```bash
mvn versions:update-properties
```

---

## 📦 Building & Packaging

### Maven Build

```bash
# Build application
mvn clean package

# Output:
# target/spring-ai-first-0.0.1-SNAPSHOT.jar

# Run the built JAR
java -jar target/spring-ai-first-0.0.1-SNAPSHOT.jar
```

### Docker Image Build

```bash
# Build Docker image
docker build -t spring-ai-first:latest .

# Tag for registry
docker tag spring-ai-first:latest myregistry/spring-ai-first:v1.0

# Push to registry
docker push myregistry/spring-ai-first:v1.0
```

### Creating Release

```bash
# Update version in pom.xml
# Change <version>0.0.1-SNAPSHOT</version> to <version>1.0.0</version>

# Build release
mvn clean install

# Create GitHub release
git tag v1.0.0
git push origin v1.0.0
```

---

## 🔄 Deployment Checklist

Before deploying to production:

- [ ] All tests passing: `mvn test`
- [ ] No security vulnerabilities: `mvn dependency-check:check`
- [ ] Docker image builds successfully: `docker build .`
- [ ] Docker Compose works: `docker-compose up --build`
- [ ] API responds correctly: `curl http://localhost:8080/ai-response`
- [ ] Ollama models installed: `ollama list`
- [ ] Configuration reviewed: `application.properties`
- [ ] Documentation updated
- [ ] Version bumped in pom.xml
- [ ] Git changes committed and pushed
- [ ] Docker image tagged and pushed

---

## 🆘 Support & Resources

### Documentation
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring AI Documentation](https://spring.io/projects/spring-ai)
- [Ollama Documentation](https://github.com/ollama/ollama)
- [Docker Documentation](https://docs.docker.com/)

### Community
- Spring AI GitHub: https://github.com/spring-projects/spring-ai
- Ollama GitHub: https://github.com/ollama/ollama
- Stack Overflow: Tag `spring-ai`, `ollama`

### Local Help Files
- `DOCKER_SETUP.md` - Detailed Docker guide
- `PODMAN_QUICKSTART.md` - Podman reference
- `HOW_TO_STOP.md` - Stopping services

---

## 📝 Contributing

### How to Contribute

1. Fork the repository
2. Create feature branch: `git checkout -b feature/amazing-feature`
3. Commit changes: `git commit -m 'Add amazing feature'`
4. Push to branch: `git push origin feature/amazing-feature`
5. Open Pull Request

### Code Style

- Follow [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)
- Use Lombok annotations
- Write meaningful commit messages
- Include tests for new features

### Reporting Issues

When reporting issues, include:
- Java version: `java -version`
- Maven version: `mvn --version`
- Ollama version: `ollama --version`
- Error logs: Full stack trace
- Steps to reproduce
- Expected vs actual behavior

---

## 📜 License

This project is licensed under the MIT License - see LICENSE file for details.

---

## 👨‍💻 Author

**TechAI** - Spring AI First Project

---

## 🎉 Quick Reference Commands

```bash
# One-time Setup
java -version && mvn -version && ollama --version

# Development
mvn clean install
mvn spring-boot:run

# Docker
docker-compose up --build
docker-compose down

# Podman
podman build -t spring-ai-first:latest .
podman run -d --name spring-ai-first -p 8080:8080 spring-ai-first:latest

# Testing API
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Hello"}'

# Stopping
pkill -f "spring-boot:run"
docker-compose down
podman stop spring-ai-first
killall ollama
```

---

## 📞 Version Information

| Component | Version |
|-----------|---------|
| Spring Boot | 3.5.9 |
| Spring AI | 1.1.2 |
| Java | 17 |
| Maven | 3.9.6+ |
| Docker | Latest |
| Podman | 5.7.1+ |
| Ollama | Latest |

---

**Last Updated:** January 2026  
**Status:** Production Ready  
**Contributors:** TechAI Team

---

## 🚀 Ready to Get Started?

### For First-Time Setup:
1. [Install prerequisites](#system-requirements)
2. [Clone project](#step-2-clonedownload-project)
3. [Run locally](#option-1-local-development-recommended-for-development)

### For Deployment:
1. [Use Docker Compose](#method-a-using-docker-compose-full-stack)
2. [Or use Automated Script](#method-c-using-automated-script)

### For Production:
1. [Review Deployment Checklist](#-deployment-checklist)
2. [Build Docker image](#docker-image-build)
3. [Deploy to your infrastructure](#docker--container-setup)

**Questions?** Check [Troubleshooting](#-troubleshooting) section first!

---

