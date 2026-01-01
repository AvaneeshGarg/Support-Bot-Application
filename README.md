# Support Bot Application

Spring Boot service for AI-assisted customer support with FAQ lookup, chat analytics, and event-driven processing.

## Features
- LLM-powered chat responses with FAQ fallback
- MongoDB persistence for users, chats, FAQs, and analytics
- Kafka-based chat event pipeline
- Spring Actuator metrics and health checks
- OpenAPI docs via springdoc

## Tech Stack
- Java 21, Spring Boot 3.5.6
- Spring Web, Validation, MongoDB
- Spring AI (OpenAI-compatible API)
- Kafka
- Springdoc OpenAPI

## Requirements
- Java 21
- Maven 3.9+
- MongoDB
- Kafka
- Groq (or OpenAI-compatible) API key

## Configuration
Environment variables override defaults in `src/main/resources/application.properties`.

- `MONGO_URI` (default: `mongodb://mongo:27017/supportbot`)
- `KAFKA_BOOTSTRAP_SERVERS` (example: `kafka:9092`)
- `SPRING_AI_OPENAI_API_KEY` (required; replace the sample key in the properties file)
- `SPRING_AI_OPENAI_BASE_URL` (optional if you are not using Groq)

## Run Locally
1) Start MongoDB and Kafka.
2) Run the app:

```bash
mvn spring-boot:run
```

App runs on `http://localhost:8080`.

## Run with Docker
```bash
docker compose up --build
```

## API Endpoints (Summary)
- `POST /api/chat/ask`
- `GET /api/chat/{id}`
- `GET /api/chat/chat-list`
- `POST /api/chat`
- `DELETE /api/chat/{id}`

- `GET /api/faq/{id}`
- `GET /api/faq/list-faqs`
- `POST /api/faq`
- `DELETE /api/faq/{id}`

- `GET /api/users/{id}`
- `GET /api/users/list-users`
- `POST /api/users`
- `DELETE /api/users/{id}`

- `GET /api/analytics/daily?date=YYYY-MM-DD`

Example request:

```bash
curl -X POST http://localhost:8080/api/chat/ask \
  -H "Content-Type: application/json" \
  -d '{"userId":"user-123","query":"How do I reset my password?"}'
```

## OpenAPI
- `http://localhost:8080/v3/api-docs`
- `http://localhost:8080/swagger-ui/index.html`

## Kubernetes
Manifests are in `Kubernetes/`.
