# Spring AI A2A

An Agent-to-Agent (A2A) demonstration built with Spring AI. This project shows how a host application can orchestrate multiple specialized AI agents (weather, flights, and hotels) through a common protocol.

## Project Aim

The goal of this project is to demonstrate a modular AI architecture where:
- a **client module** acts as an orchestrator,
- multiple **domain agents** expose specialized capabilities,
- agents can be discovered and invoked using A2A metadata and messaging.

This setup is useful for experimenting with multi-agent systems, service boundaries, and AI-powered routing across domain-specific tools.

## Modules and Their Purpose

### `spring-ai-a2a-client`
- Acts as the **entry point** for user requests.
- Discovers remote agents via their `.well-known/agent-card.json` endpoints.
- Routes user tasks to the most appropriate specialized agent.
- Exposes an HTTP API (`/client/chat`) for interacting with the system.

### `spring-ai-a2a-weather-agent`
- Handles weather-related requests.
- Provides a weather skill and integrates with the Open-Meteo API for live weather data.
- Runs as an A2A server agent.

### `spring-ai-a2a-flight-agent`
- Handles flight-related requests.
- Provides a flight search skill (currently backed by mock data).
- Runs as an A2A server agent.

### `spring-ai-a2a-hotel-agent`
- Handles hotel-related requests.
- Provides a hotel search skill (currently backed by mock data).
- Runs as an A2A server agent.

## How the Modules Interact

At runtime, the interaction flow is:

1. The client starts and loads configured agent URLs.
2. The client fetches each agent's `AgentCard` from `.well-known/agent-card.json`.
3. A user sends a query to the client endpoint.
4. The client decides which specialized agent should handle the task.
5. The client sends the request to that agent using A2A messaging.
6. The target agent executes its domain tool(s) and returns a response.
7. The client returns the final answer to the user.

## High-Level Architecture

```text
User -> spring-ai-a2a-client -> (A2A) -> weather-agent
								 (A2A) -> flight-agent
								 (A2A) -> hotel-agent
```

## Module Documentation

- Client orchestrator: [`spring-ai-a2a-client/README.md`](spring-ai-a2a-client/README.md)
- Weather agent: [`spring-ai-a2a-weather-agent/README.md`](spring-ai-a2a-weather-agent/README.md)
- Flight agent: [`spring-ai-a2a-flight-agent/README.md`](spring-ai-a2a-flight-agent/README.md)
- Hotel agent: [`spring-ai-a2a-hotel-agent/README.md`](spring-ai-a2a-hotel-agent/README.md)

## Run Locally

### Prerequisites
- Java 26 (configured in each module `pom.xml`)
- Maven Wrapper (`mvnw` / `mvnw.cmd` is included in each module)
- `OPENAI_API_KEY` environment variable

### 1) Set environment variable (PowerShell)

```powershell
$env:OPENAI_API_KEY="your-openai-api-key"
```

### 2) Start the agent services first

Run each command in a separate terminal:

```powershell
cd C:\Users\hamma\IdeaProjects\spring-ai-a2a\spring-ai-a2a-weather-agent
.\mvnw.cmd spring-boot:run
```

```powershell
cd C:\Users\hamma\IdeaProjects\spring-ai-a2a\spring-ai-a2a-flight-agent
.\mvnw.cmd spring-boot:run
```

```powershell
cd C:\Users\hamma\IdeaProjects\spring-ai-a2a\spring-ai-a2a-hotel-agent
.\mvnw.cmd spring-boot:run
```

### 3) Start the client service

```powershell
cd C:\Users\hamma\IdeaProjects\spring-ai-a2a\spring-ai-a2a-client
.\mvnw.cmd spring-boot:run
```

### 4) Send a test request

Client endpoint:
- `POST http://localhost:8080/client/chat`

PowerShell example:

```powershell
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/client/chat" -Body "Find me a flight from Paris to Berlin" -ContentType "text/plain"
```

Optional health check:

```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/client/health"
```

## Notes

- This is a demo/reference architecture for multi-agent orchestration with Spring AI.
- Weather uses a real external API; flight and hotel are currently mock implementations.
