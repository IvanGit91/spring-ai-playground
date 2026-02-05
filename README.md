# Spring AI Example

A Spring Boot REST API that demonstrates integration with multiple Large Language Model (LLM) providers, enabling developers to interact with both cloud-based (OpenAI) and local (Ollama) AI models through a unified interface.

## What It Does

This application provides a practical example of integrating multiple LLM providers into a Spring Boot application. It showcases how to handle both synchronous and streaming responses from AI models, making it easy to compare different providers or implement fallback strategies. Whether you're building a chatbot, content generation tool, or AI-powered feature, this project demonstrates the core patterns you'll need.

## Key Features

- **Multi-Provider Support**: Seamlessly integrate with OpenAI's GPT models and locally-hosted Ollama models
- **Dual Response Modes**: Handle both complete responses and real-time streaming for better user experience
- **RESTful API Design**: Clean, intuitive endpoints for chat interactions
- **Reactive Streaming**: Leverage Spring WebFlux for efficient, non-blocking streaming responses
- **Flexible Configuration**: Externalized configuration for easy model and provider switching
- **Production-Ready Structure**: Organized service layer architecture following Spring Boot best practices

## Prerequisites

- Java 24 or higher
- Maven 3.6+
- OpenAI API key (for OpenAI endpoints)
- Ollama installed and running locally (for Ollama endpoints)

## Configuration

Before running the application, configure your API keys and model preferences in `src/main/resources/application.yml`:

```yaml
openai:
  api-key: your-openai-api-key-here
  model: gpt-4  # or gpt-3.5-turbo, o4-mini, etc.

ollama:
  url: http://localhost:11434
  model: mistral  # or llama3.2, codellama, etc.
```

**Important**: Replace the OpenAI API key with your own. The application expects Ollama to be running on the default port (11434).

### Setting Up Ollama

1. Install Ollama from [ollama.ai](https://ollama.ai/)
2. Pull your desired model: `ollama pull mistral`
3. Start Ollama service (usually starts automatically)

## Installation & Running

```bash
# Clone the repository
git clone <repository-url>
cd SpringAiPlayground

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`.

## API Endpoints

### 1. Chat with OpenAI

Send a prompt to OpenAI and receive a complete response.

**Endpoint**: `POST /api/ai/chatOpenAI`

**Request Body**:
```json
{
  "prompt": "Explain quantum computing in simple terms"
}
```

**Response**: Plain text response from OpenAI

**Example**:
```bash
curl -X POST http://localhost:8080/api/ai/chatOpenAI \
  -H "Content-Type: application/json" \
  -d '{"prompt": "What is Spring Boot?"}'
```

### 2. Chat with Ollama

Send a prompt to Ollama and receive a complete response.

**Endpoint**: `POST /api/ai/chat`

**Request Body**:
```json
{
  "prompt": "Write a haiku about coding"
}
```

**Response**: Plain text response from Ollama

**Example**:
```bash
curl -X POST http://localhost:8080/api/ai/chat \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Explain microservices"}'
```

### 3. Stream Response from Ollama

Send a prompt to Ollama and receive a streaming response (Server-Sent Events).

**Endpoint**: `POST /api/ai/stream`

**Request Body**:
```json
{
  "prompt": "Tell me a story about a robot"
}
```

**Response**: Text stream (Server-Sent Events)

**Example**:
```bash
curl -X POST http://localhost:8080/api/ai/stream \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Count from 1 to 10 slowly"}' \
  --no-buffer
```

## Project Structure

```
spring-ai-playground/
├── src/main/java/org/personal/me/springaiplayground/
│   ├── controller/
│   │   └── AiController.java          # REST endpoints
│   ├── service/
│   │   ├── OpenAiService.java         # OpenAI integration
│   │   └── LlmService.java            # Ollama integration
│   ├── payload/
│   │   ├── request/
│   │   │   └── OpenAiRequest.java     # OpenAI request DTOs
│   │   └── response/
│   │       └── OpenAiResponse.java    # OpenAI response DTOs
│   ├── dto/
│   │   └── OllamaStreamChunk.java     # Ollama streaming DTOs
│   └── SpringAiPlaygroundApplication.java
└── src/main/resources/
    └── application.yml                 # Configuration
```

## Technology Stack

- **Spring Boot 3.4.5**: Core framework
- **Spring WebFlux**: Reactive streaming support
- **Spring Web**: RESTful API endpoints
- **WebClient**: HTTP client for Ollama API calls
- **RestTemplate**: HTTP client for OpenAI API calls
- **Lombok**: Reduces boilerplate code
- **Jackson**: JSON processing

## Use Cases

- Chatbot backends with multiple LLM provider support
- AI-powered content generation APIs
- Prototyping LLM integrations before production deployment
- Comparing responses from different AI models
- Learning Spring Boot reactive programming patterns
- Building AI-assisted development tools

## Security Notes

- Never commit API keys to version control
- Use environment variables or secure configuration management for production
- Consider implementing rate limiting for production deployments
- Add authentication/authorization for public-facing dep/loyments

## Future Enhancements

Potential areas for expansion:
- Add conversation history/context management
- Implement retry logic and circuit breakers
- Add support for additional LLM providers (Anthropic Claude, Google PaLM, etc.)
- Include token counting and cost tracking
- Add comprehensive error handling and validation
- Implement caching for repeated queries

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.