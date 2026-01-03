# Spring AI First - Ollama Integration

A Spring Boot application that integrates with **Ollama** for local AI model inference. This project demonstrates how to use Spring AI to generate AI responses using locally running language models.

## Project Overview

This is a getting-started example that showcases:
- Spring Boot 3.5.9 with Spring AI 1.1.2
- Integration with Ollama for local LLM inference
- RESTful API endpoint for AI-powered responses
- Easy configuration for different models

## Features

- ✅ Local AI model integration via Ollama
- ✅ Simple REST API endpoint for generating AI responses
- ✅ Configurable model and temperature settings
- ✅ Input validation with Lombok
- ✅ Clean architecture with Service layer pattern

## Prerequisites

Before running this application, ensure you have:

1. **Java 17+** installed
2. **Maven 3.6+** for building the project
3. **Ollama** installed and running on your machine
   - Download from: [ollama.ai](https://ollama.ai)
   - Ensure the Ollama server is running (default: `http://localhost:11434`)

## Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/techai2246/springAI.git
cd spring-ai-first
```

### 2. Install Ollama

- Download and install Ollama from [ollama.ai](https://ollama.ai)
- Start the Ollama service:
  ```bash
  ollama serve
  ```

### 3. Pull a Language Model

```bash
# Pull the Llama 3 model (default in this project)
ollama pull llama3

# Or pull other models:
ollama pull llama2
ollama pull mistral
ollama pull neural-chat
```

### 4. Build the Project

```bash
./mvnw clean install
```

### 5. Run the Application

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## Configuration

Edit `src/main/resources/application.properties` to customize:

```properties
# Ollama server base URL
spring.ai.ollama.base-url=http://localhost:11434

# Model name (must be pulled via 'ollama pull')
spring.ai.ollama.chat.model=llama3

# Model temperature (0.0 - 1.0)
# Lower = more deterministic, Higher = more creative
spring.ai.ollama.chat.options.temperature=0.7

# Application name
spring.application.name=spring-ai-first
```

### Available Models

Popular models you can use with Ollama:
- `llama3` - Meta's Llama 3 (recommended, ~7B)
- `llama2` - Meta's Llama 2
- `mistral` - Mistral 7B
- `neural-chat` - Intel's Neural Chat
- `orca-mini` - Orca Mini 3B
- `dolphin-mixtral` - Dolphin Mixtral

Pull any model using:
```bash
ollama pull <model-name>
```

## API Usage

### Endpoint: Generate AI Response

**POST** `/ai-response`

**Request Body:**
```json
{
  "prompt": "What is machine learning?"
}
```

**Response (Success - 200):**
```json
"Machine learning is a subset of artificial intelligence that enables systems to learn and improve from experience without being explicitly programmed..."
```

**Response (Error - 400):**
```json
"Invalid prompt or no response generated."
```

### Example with cURL

```bash
curl -X POST http://localhost:8080/ai-response \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Explain quantum computing in simple terms"}'
```

### Example with Java HttpClient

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

## Project Structure

```
spring-ai-first/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/techai/ai/spring_ai_first/
│   │   │       ├── SpringAiFirstApplication.java     # Main entry point
│   │   │       ├── controller/
│   │   │       │   └── AiController.java              # REST controller
│   │   │       ├── service/
│   │   │       │   └── AiService.java                 # Business logic
│   │   │       └── model/
│   │   │           └── Request.java                   # Request DTO
│   │   └── resources/
│   │       └── application.properties                 # Configuration
│   └── test/
│       └── java/...                                   # Test files
├── pom.xml                                            # Maven dependencies
├── mvnw                                               # Maven wrapper (Unix)
├── mvnw.cmd                                           # Maven wrapper (Windows)
└── README.md                                          # This file
```

## Key Components

### AiController
REST endpoint handler that accepts prompts and returns AI-generated responses.

```java
@PostMapping("/ai-response")
public ResponseEntity<String> getAiResponse(@RequestBody Request request)
```

### AiService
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

### Request Model
Data transfer object for API requests with validation.

```java
@Data
public class Request {
    @Valid
    @NotNull
    private String prompt;
}
```

## Dependencies

Main dependencies used in this project:

- **Spring Boot Starter Web** - RESTful web service support
- **Spring AI Starter Ollama** - Ollama integration
- **Lombok** - Boilerplate code reduction
- **Spring Boot DevTools** - Development convenience

See `pom.xml` for the complete dependency list.

## Troubleshooting

### Issue: "Connection refused" to Ollama

**Solution:** Ensure Ollama is running and accessible at `http://localhost:11434`
```bash
# Check if Ollama is running
curl http://localhost:11434/api/tags

# If not running, start Ollama
ollama serve
```

### Issue: Model not found

**Solution:** Pull the model first
```bash
ollama pull llama3
```

### Issue: Response is slow

**Solution:** 
- This is normal for local models; response time depends on your hardware
- Reduce `temperature` in `application.properties` for faster (but less creative) responses
- Try a smaller model like `orca-mini` or `dolphin-mixtral`

### Issue: Out of memory (OOM)

**Solution:** 
- Allocate more RAM to Ollama in settings
- Use a smaller model
- Check available system memory

## Performance Tips

1. **Temperature tuning**: Lower values (0.1-0.3) for precise tasks, higher (0.7-1.0) for creative tasks
2. **Model selection**: Use smaller models for faster responses (orca-mini, dolphin-mixtral)
3. **Hardware**: GPU support significantly improves performance
4. **Batch requests**: For multiple prompts, optimize by batching calls

## License

This project is open source and available under the MIT License.

## References

- [Spring AI Documentation](https://docs.spring.io/spring-ai/reference/)
- [Ollama Documentation](https://github.com/ollama/ollama)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/)

## Support

For issues or questions:
1. Check the Troubleshooting section above
2. Review Spring AI and Ollama documentation
3. Ensure all prerequisites are installed and configured

## Future Enhancements

Possible improvements for this project:
- [ ] Add prompt history/caching
- [ ] Support for streaming responses
- [ ] Multiple model support switching
- [ ] Web UI for testing
- [ ] Request rate limiting
- [ ] Response logging and analytics
- [ ] Support for other AI providers (Gemini, OpenAI, etc.)

---

**Happy coding with Spring AI and Ollama!** 🚀

