# 🚀 Spring AI First – Docker Compose Based Setup

> **Spring Boot + Spring AI + Ollama**  
> A production-ready REST API that integrates **Spring AI** with **Ollama (local LLM)** using **Docker Compose only**.

✅ **No shell scripts**  
✅ **No `run-docker.sh`**  
✅ **Single source of truth: `docker-compose.yml`**

---

## 📌 Project Overview

**Spring AI First** demonstrates how to build an AI-powered REST API using:
- Spring Boot
- Spring AI
- Ollama (local LLM runtime)
- PostgreSQL

The entire stack runs using **Docker Compose (v2)** and works with **Docker or Podman (via alias)**.

---

## ✨ Key Features

- Spring Boot REST API (`/ai-response`)
- Spring AI (Ollama integration)
- Local LLM inference (llama3, mistral, etc.)
- PostgreSQL persistence
- Docker Compose orchestration
- Podman compatible
- No external scripts required

---

## 🏗️ Architecture

```
Client
  ↓
Spring Boot API (8080)
  ↓
Spring AI ChatModel
  ↓
Ollama LLM (11434)

PostgreSQL (5432)
```

All services communicate inside a **Docker Compose network**.

---

## 🧱 Technology Stack

| Component | Version |
|---------|--------|
| Java | 17 |
| Spring Boot | 3.5.x |
| Spring AI | 1.1.2 |
| Ollama | Latest |
| PostgreSQL | 16 |
| Docker / Podman | Latest |

---

## 📂 Project Structure

```
spring-ai-first/
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/techai/ai/spring_ai_first/
    │   └── resources/application.properties
    └── test/
```

---

## ⚙️ Prerequisites

Ensure the following are installed:

- Docker **or** Podman
- `docker compose` command available (Podman alias is fine)
- Minimum **8 GB RAM** (recommended for LLMs)

Verify:
```bash
docker compose version
```

---

## 🚀 Getting Started (Step-by-Step)

### 🔹 Step 1: Pull Ollama Model (One-Time Setup)

Ollama requires a running server to pull models. This step is done **once**.

#### Terminal 1 – Start Ollama temporarily
```bash
podman run -it --rm \
  -p 11434:11434 \
  -v ollama_data:/root/.ollama \
  ollama/ollama serve
```

Wait until:
```
Listening on 0.0.0.0:11434
```

#### Terminal 2 – Pull the model
```bash
podman exec -it $(podman ps -q --filter ancestor=ollama/ollama) ollama pull llama3
```

After success, stop the server:
```
CTRL + C
```

The model is now persisted in the `ollama_data` volume.

---

### 🔹 Step 2: Start the Full Stack

```bash
docker compose up --build
```

Services started:
- Spring AI app → `http://localhost:8080`
- Ollama → `http://localhost:11434`
- PostgreSQL → `localhost:5432`

---

## 🧪 Verify Setup

### Check containers
```bash
docker ps
```

### Check Ollama models
```bash
docker exec -it ollama-service ollama list
```

### Check Ollama API
```bash
curl http://localhost:11434/api/tags
```

---

## 📡 API Documentation

### POST `/ai-response`

**Request**
```json
{
  "prompt": "What is Spring AI?"
}
```

**cURL Example**
```bash
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt":"Hello"}'
```

**Response**
```
AI-generated text response
```

---

## 🐳 Docker Compose Overview

### Services

| Service | Port | Description |
|------|------|-------------|
| spring-ai-app | 8080 | Spring Boot REST API |
| ollama | 11434 | Local LLM runtime |
| postgres | 5432 | Database |

### Networking
- Internal Docker bridge network
- Spring connects to Ollama using `http://ollama:11434`

---

## 🔧 Configuration

### application.properties

```properties
spring.application.name=spring-ai-first
spring.ai.ollama.base-url=http://ollama:11434
spring.ai.ollama.chat.model=llama3
spring.ai.ollama.chat.options.temperature=0.7
```

Environment variables can override these in Docker Compose.

---

## 🛑 Stopping the Stack

```bash
docker compose down
```

To remove volumes (including models & DB data):
```bash
docker compose down -v
```

---

## 🆘 Troubleshooting

### ❌ Model not found
```bash
ollama list
```
Pull again if needed:
```bash
ollama pull llama3
```

---

### ❌ Cannot connect to Ollama

Check:
```bash
curl http://localhost:11434/api/tags
```

Ensure Ollama container is running:
```bash
docker ps | grep ollama
```

---

### ❌ Port already in use

```bash
lsof -i :8080
kill -9 <PID>
```

---

## ✅ Final Notes

- This project intentionally **avoids custom scripts**
- Docker Compose is the **only supported runtime**
- Works with Docker Desktop and Podman
- Recommended for local development and production-like environments

---

## 📝 License

MIT License

---

**Last Updated:** January 2026  
**Status:** Production Ready ✅

