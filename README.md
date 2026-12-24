# Support Bot

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen)

A customer support backend built with Spring Boot. It answers questions from a curated FAQ first and falls back to a large language model when no FAQ matches. Every conversation is stored in MongoDB and published to Kafka, where a consumer builds daily analytics.

## Contents

- [Features](#features)
- [Architecture](#architecture)
- [Tech stack](#tech-stack)
- [Getting started](#getting-started)
- [Configuration](#configuration)
- [API reference](#api-reference)
- [Monitoring](#monitoring)
- [Testing](#testing)
- [Deploying to Kubernetes](#deploying-to-kubernetes)
- [Project structure](#project-structure)
- [Known limitations](#known-limitations)

## Features

- **FAQ-first answers:** known questions are answered from MongoDB without calling the LLM.
- **LLM fallback:** other questions go to Groq by default, or to any OpenAI-compatible API.
- **Event-driven analytics:** daily totals, FAQ and AI hits, and average response time are computed from Kafka events.
- **Language detection:** the query language is recorded for AI-answered chats.
- **Observability:** Actuator health probes and a custom response-time metric.
- **Interactive API docs:** Swagger UI is generated from the code.

## Architecture

<p align="center">
  <img src="docs/architecture.svg" alt="A client posts a question to the chat API. If an FAQ matches, its answer is used; otherwise the LLM API answers. The chat is saved to MongoDB and published to the Kafka topic chat-events, where the analytics consumer updates the daily totals in MongoDB.">
</p>

Analytics are updated asynchronously, so a new chat can take a moment to appear in the daily report.

## Tech stack

| Area | Technology |
| --- | --- |
| Language and framework | Java 21, Spring Boot 3.5.6 |
| AI | Spring AI (OpenAI-compatible client), Groq `llama-3.3-70b-versatile` |
| Database | MongoDB 7 |
| Messaging | Apache Kafka (Confluent Platform 7.5.0) |
| API docs | springdoc-openapi |
| Build and deployment | Maven, Docker, Kubernetes |

## Getting started

### Prerequisites

- Docker with Docker Compose
- An API key from [Groq](https://console.groq.com/keys) or another OpenAI-compatible provider
- JDK 21 or later, only if you run the application outside Docker

### Run everything with Docker Compose

```bash
git clone https://github.com/AvaneeshGarg/Support-Bot-Application.git
cd Support-Bot-Application

cp .env.example .env        # then set SPRING_AI_OPENAI_API_KEY in .env
docker compose up --build
```

The API is available at `http://localhost:8080`, and Swagger UI at `http://localhost:8080/swagger-ui/index.html`.

### Run the application from source

Complete the `.env` step above, then start only the infrastructure in Docker. The default settings already point to it.

```bash
docker compose up -d mongo kafka

export SPRING_AI_OPENAI_API_KEY=your-groq-api-key
./mvnw spring-boot:run
```

In Windows PowerShell, use these commands for the second step:

```powershell
$env:SPRING_AI_OPENAI_API_KEY = "your-groq-api-key"
.\mvnw.cmd spring-boot:run
```

### Try it out

Add an FAQ, then ask the same question:

```bash
curl -X POST http://localhost:8080/api/faq \
  -H "Content-Type: application/json" \
  -d '{"question":"How do I reset my password?","answer":"Use the Forgot password link on the sign-in page.","active":true}'

curl -X POST http://localhost:8080/api/chat/ask \
  -H "Content-Type: application/json" \
  -d '{"userId":"user-123","query":"How do I reset my password?"}'
```

Example response:

```json
{
  "userId": "user-123",
  "query": "How do I reset my password?",
  "response": "Use the Forgot password link on the sign-in page.",
  "aiGenerated": false,
  "responseSource": "FAQ",
  "timestamp": "2026-01-15T10:30:00",
  "responseTime": 12,
  "language": null
}
```

Any question that is not in the FAQ is answered by the LLM and returned with `"responseSource": "AI"`.

## Configuration

Settings are read from environment variables. Defaults are in [`application.properties`](src/main/resources/application.properties).

| Variable | Required | Default | Description |
| --- | --- | --- | --- |
| `SPRING_AI_OPENAI_API_KEY` | Yes | none | API key for the LLM provider. The application does not start without it. |
| `SPRING_AI_OPENAI_BASE_URL` | No | `https://api.groq.com/openai` | Base URL of an OpenAI-compatible API |
| `SPRING_AI_OPENAI_CHAT_OPTIONS_MODEL` | No | `llama-3.3-70b-versatile` | Model name |
| `MONGO_URI` | No | `mongodb://localhost:27017/supportbot` | MongoDB connection string |
| `KAFKA_BOOTSTRAP_SERVERS` | No | `localhost:9092` | Kafka bootstrap servers |

Docker Compose reads only `SPRING_AI_OPENAI_API_KEY` from `.env`. To override another setting there, add it to the `support-bot` service in `docker-compose.yml`.

Never commit API keys. `.env` and `k8s/support-bot-secrets.yaml` are ignored by Git.

## API reference

| Method | Path | Description |
| --- | --- | --- |
| `POST` | `/api/chat/ask` | Ask a question; `userId` and `query` are required |
| `POST` | `/api/chat` | Store a chat message without generating an answer |
| `GET` | `/api/chat/chat-list` | List all chat messages |
| `GET` | `/api/chat/{id}` | Get a chat message |
| `DELETE` | `/api/chat/{id}` | Delete a chat message |
| `POST` | `/api/faq` | Create an FAQ; `question` and `answer` are required |
| `GET` | `/api/faq/list-faqs` | List all FAQs |
| `GET` | `/api/faq/{id}` | Get an FAQ |
| `DELETE` | `/api/faq/{id}` | Delete an FAQ |
| `POST` | `/api/users` | Create a user |
| `GET` | `/api/users/list-users` | List all users |
| `GET` | `/api/users/{id}` | Get a user |
| `DELETE` | `/api/users/{id}` | Delete a user |
| `GET` | `/api/analytics/daily?date=YYYY-MM-DD` | Get analytics for a day; `date` defaults to today |

Posting an FAQ, user or chat message with an existing ID replaces the stored record. Requests that fail validation return `400` with the invalid fields listed under `details`.

Full request and response schemas are available from:

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- Generated OpenAPI document: `http://localhost:8080/v3/api-docs`
- Static specification: [`support-bot-api.yml`](src/main/resources/openapi/support-bot-api.yml)

## Monitoring

| Endpoint | Purpose |
| --- | --- |
| `/actuator/health` | Overall health, including MongoDB |
| `/actuator/health/liveness` | Liveness probe |
| `/actuator/health/readiness` | Readiness probe |
| `/actuator/metrics` | Available metrics |
| `/actuator/metrics/chat.response.time` | Response time, tagged by `source` (`FAQ` or `AI`); appears after the first chat |

## Testing

```bash
./mvnw test
```

The tests need no API key, MongoDB or Kafka.

## Deploying to Kubernetes

The manifests in [`k8s/`](k8s) deploy the application with single-node MongoDB, Kafka and ZooKeeper. They are intended for local clusters such as Docker Desktop, minikube or kind.

1. Build the image, and load it into the cluster if the cluster does not share your local Docker images:

   ```bash
   docker build -t support-bot:latest .

   minikube image load support-bot:latest       # minikube
   kind load docker-image support-bot:latest    # kind
   ```

2. Create the secret file and set your API key in it:

   ```bash
   cp k8s/support-bot-secrets.yaml.example k8s/support-bot-secrets.yaml
   ```

3. Deploy and wait for the rollout:

   ```bash
   kubectl apply -f k8s/
   kubectl rollout status deployment/support-bot
   ```

4. Open the service at `http://<node-ip>:30080`, or forward it to your machine:

   ```bash
   kubectl port-forward service/support-bot-service 8080:8080
   ```

## Project structure

```text
.
├── docs/                       Architecture diagram and its Mermaid source
├── k8s/                        Kubernetes manifests, one file per component
├── src/main/java/com/avaneesh/support_bot/
│   ├── aspects/                Service-layer logging
│   ├── controller/             REST endpoints
│   ├── dto/                    Request and response models
│   ├── entities/               MongoDB documents
│   ├── exceptions/             Global error handling
│   ├── kafka/                  Chat event producer, consumer and analytics processor
│   ├── repositories/           Spring Data repositories
│   ├── services/               Chat, FAQ, LLM, metrics and analytics logic
│   └── utils/                  Language detection
├── src/main/resources/         Application settings and OpenAPI specification
├── src/test/                   Tests
├── .env.example                Template for local secrets
├── docker-compose.yml          Full local stack
├── Dockerfile                  Multi-stage image build
└── pom.xml                     Maven build
```

## Known limitations

- **No authentication:** every endpoint is open, including those that list and delete users. Add access control before exposing the service.
- **Exact FAQ matching:** a query must equal the stored question, ignoring case. The `active` flag is stored but not used for filtering.
- **Conversation logging:** queries and responses are written to the application log at `INFO` level.
- **Temporary MongoDB storage:** the Compose and Kubernetes setups define no named or persistent volume for MongoDB, so data can be lost when its container is recreated.
