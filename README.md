# 🤖 Spring AI First - Ollama Integration

<div align="center">

![Spring AI](https://img.shields.io/badge/Spring%20AI-1.1.2-green?style=flat-square&logo=spring)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.9-green?style=flat-square&logo=springboot)
![Java](https://img.shields.io/badge/Java-17%2B-orange?style=flat-square&logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-3.6%2B-C71A36?style=flat-square&logo=apache-maven)
![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)
![Status](https://img.shields.io/badge/Status-Active-success?style=flat-square)

> 🚀 A powerful Spring Boot application that integrates with **Ollama** for local AI model inference. Generate AI responses using locally running language models with ease!

[Features](#-features) • [Quick Start](#-quick-start) • [Configuration](#-configuration) • [API Docs](#-api-usage) • [Troubleshooting](#-troubleshooting)

</div>

---

## 📋 Project Overview

This is a getting-started example that showcases:

```
🎯 Spring Boot 3.5.9 + Spring AI 1.1.2
🔌 Seamless Ollama integration for local LLM inference
🌐 RESTful API endpoint for AI-powered responses
⚙️  Easy configuration for different models
```

---

## ✨ Features

| Feature | Description |
|---------|-------------|
| 🌍 **Local AI Integration** | Run language models locally with Ollama |
| 🔗 **Simple REST API** | Easy-to-use endpoint for generating responses |
| ⚙️ **Highly Configurable** | Switch models and tune parameters easily |
| ✅ **Input Validation** | Built-in request validation with Lombok |
| 🏗️ **Clean Architecture** | Well-organized service layer pattern |
| ⚡ **Development Ready** | Spring DevTools included for rapid development |

## 📦 Prerequisites

Before running this application, ensure you have the following installed:

| Requirement | Version | Link |
|-------------|---------|------|
| ☕ **Java** | 17+ | [Download](https://www.oracle.com/java/technologies/javase-downloads.html) |
| 🏗️ **Maven** | 3.6+ | [Download](https://maven.apache.org/download.cgi) |
| 🦙 **Ollama** | Latest | [Download](https://ollama.ai) |

> 🔍 **Quick Check:** Run `java -version`, `mvn -version`, and `ollama --version` to verify installations

## 🚀 Quick Start

### Step 1️⃣ Clone the Repository

```bash
git clone https://github.com/techai2246/springAI.git
cd spring-ai-first
```

### Step 2️⃣ Install & Start Ollama

```bash
# Download from https://ollama.ai

# Start the Ollama service
ollama serve
```

### Step 3️⃣ Pull a Language Model

```bash
# Pull Llama 3 (default model for this project)
ollama pull llama3

# 💡 Other popular models:
# ollama pull llama2
# ollama pull mistral
# ollama pull neural-chat
# ollama pull dolphin-mixtral
```

### Step 4️⃣ Build the Project

```bash
./mvnw clean install
```

### Step 5️⃣ Run the Application

```bash
./mvnw spring-boot:run
```

> ✅ Application running at: **http://localhost:8080**

## ⚙️ Configuration

Edit `src/main/resources/application.properties` to customize:

```properties
# 🌐 Ollama server connection
spring.ai.ollama.base-url=http://localhost:11434

# 🤖 Model selection (must be pulled via 'ollama pull')
spring.ai.ollama.chat.model=llama3

# 🎛️ Temperature (0.0 - 1.0)
#    0.0-0.3 = deterministic, focused answers
#    0.7 = balanced (default)
#    0.8-1.0 = creative, varied responses
spring.ai.ollama.chat.options.temperature=0.7

# 📱 Application name
spring.application.name=spring-ai-first
```

### 🦙 Available Models

| Model | Size | Speed | Recommended For |
|-------|------|-------|-----------------|
| `llama3` | ~7B | Medium | ⭐ General purpose (recommended) |
| `mistral` | 7B | Fast | 🚀 Speed-focused tasks |
| `neural-chat` | 7B | Medium | 💬 Conversational AI |
| `orca-mini` | 3B | Very Fast | 📱 Resource-constrained devices |
| `dolphin-mixtral` | 12B | Slower | 🎯 Complex reasoning |
| `llama2` | 7B | Medium | 🔄 Alternative to Llama 3 |

```bash
# Pull any model with:
ollama pull <model-name>

# List installed models:
ollama list
```

## 🌐 API Usage

### 📡 Endpoint: Generate AI Response

**`POST`** `/ai-response`

#### Request Body

```json
{
  "prompt": "What is machine learning?"
}
```

#### Success Response (200)

```json
"Machine learning is a subset of artificial intelligence that enables systems to learn and improve from experience without being explicitly programmed..."
```

#### Error Response (400)

```json
{
  "error": "Invalid prompt or no response generated."
}
```

---

### 💻 Usage Examples

#### 🔵 cURL

```bash
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Explain quantum computing in simple terms"}'
```

#### ☕ Java HttpClient

```java
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class AiClient {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        String json = "{\"prompt\": \"Hello, what can you do?\"}";
        
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:8080/ai-response"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();
        
        HttpResponse<String> response = client.send(request, 
            HttpResponse.BodyHandlers.ofString());
        
        System.out.println(response.body());
    }
}
```

#### 🐍 Python (requests)

```python
import requests

url = "http://localhost:8080/ai-response"
payload = {"prompt": "What is Spring AI?"}
headers = {"Content-Type": "application/json"}

response = requests.post(url, json=payload, headers=headers)
print(response.text)
```

#### 🟢 Node.js (fetch)

```javascript
const prompt = "Explain Spring Boot in one sentence";
const payload = { prompt };

fetch("http://localhost:8080/ai-response", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload)
})
.then(res => res.text())
.then(data => console.log(data));
```

## 📁 Project Structure

```
spring-ai-first/
│
├── 📂 src/
│   ├── 📂 main/
│   │   ├── 📂 java/com/techai/ai/spring_ai_first/
│   │   │   ├── 📄 SpringAiFirstApplication.java     # 🚀 Main entry point
│   │   │   ├── 📂 controller/
│   │   │   │   └── 📄 AiController.java              # 🌐 REST controller
│   │   │   ├── 📂 service/
│   │   │   │   └── 📄 AiService.java                 # ⚙️ Business logic
│   │   │   └── 📂 model/
│   │   │       └── 📄 Request.java                   # 📋 Request DTO
│   │   └── 📂 resources/
│   │       └── 📄 application.properties             # ⚙️ Configuration
│   └── 📂 test/
│       └── 📂 java/...                               # 🧪 Test files
│
├── 📄 pom.xml                                        # 📦 Maven configuration
├── 📄 mvnw                                           # 🔧 Maven wrapper (Unix)
├── 📄 mvnw.cmd                                       # 🔧 Maven wrapper (Windows)
└── 📄 README.md                                      # 📖 This file
```

## 🔧 Key Components

### 🌐 AiController
REST endpoint handler that accepts prompts and returns AI-generated responses.

```java
@PostMapping("/ai-response")
public ResponseEntity<String> getAiResponse(@RequestBody Request request)
```

### ⚙️ AiService
Service layer that handles communication with the ChatModel (Ollama).

```java
@Service
@AllArgsConstructor
public class AiService {
    private ChatModel chatModel;
    
    public String generateResponse(String prompt) {
        return chatModel.call(prompt);
    }
}
```

### 📋 Request Model
Data transfer object for API requests with validation.

```java
@Data
public class Request {
    @Valid
    @NotNull
    private String prompt;
}
```

## 📦 Dependencies

Main dependencies used in this project:

- 🌐 **Spring Boot Starter Web** - RESTful web service support
- 🦙 **Spring AI Starter Ollama** - Ollama integration
- 🔨 **Lombok** - Boilerplate code reduction
- ⚡ **Spring Boot DevTools** - Development convenience

See `pom.xml` for the complete dependency list.

## 🔍 Troubleshooting

### ❌ Issue: "Connection refused" to Ollama

**✅ Solution:** Ensure Ollama is running and accessible at `http://localhost:11434`
```bash
# Check if Ollama is running
curl http://localhost:11434/api/tags

# If not running, start Ollama
ollama serve
```

### ❌ Issue: Model not found

**✅ Solution:** Pull the model first
```bash
ollama pull llama3
```

### ❌ Issue: Response is slow

**✅ Solution:** 
- This is normal for local models; response time depends on your hardware
- Reduce `temperature` in `application.properties` for faster (but less creative) responses
- Try a smaller model like `orca-mini` or `dolphin-mixtral`

### ❌ Issue: Out of memory (OOM)

**✅ Solution:** 
- Allocate more RAM to Ollama in settings
- Use a smaller model
- Check available system memory

## ⚡ Performance Tips

1. **🎛️ Temperature tuning**: Lower values (0.1-0.3) for precise tasks, higher (0.7-1.0) for creative tasks
2. **📦 Model selection**: Use smaller models for faster responses (orca-mini, dolphin-mixtral)
3. **🖥️ Hardware**: GPU support significantly improves performance
4. **📨 Batch requests**: For multiple prompts, optimize by batching calls

## 📜 License

This project is open source and available under the **MIT License**.

## 📚 References

- 📖 [Spring AI Documentation](https://docs.spring.io/spring-ai/reference/)
- 🦙 [Ollama Documentation](https://github.com/ollama/ollama)
- 🚀 [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/)

## 💬 Support

For issues or questions:
1. ✅ Check the Troubleshooting section above
2. ✅ Review Spring AI and Ollama documentation
3. ✅ Ensure all prerequisites are installed and configured

## 🎯 Future Enhancements

Possible improvements for this project:
- [ ] 💾 Add prompt history/caching
- [ ] 🌊 Support for streaming responses
- [ ] 🔄 Multiple model support switching
- [ ] 🎨 Web UI for testing
- [ ] ⏱️ Request rate limiting
- [ ] 📊 Response logging and analytics
- [ ] 🔗 Support for other AI providers (Gemini, OpenAI, etc.)

---

<div align="center">

**Happy coding with Spring AI and Ollama!** 🚀

Made with ❤️ by the Spring AI Community

[⬆ Back to Top](#-spring-ai-first---ollama-integration)

</div>

