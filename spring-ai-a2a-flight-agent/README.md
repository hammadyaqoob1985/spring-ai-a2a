# Spring AI A2A Flight Agent

A specialized flight domain agent for the Spring AI A2A demo. This service exposes flight capabilities to other agents/clients through the A2A protocol and uses OpenAI with module-local tools.

## Purpose

This module is responsible for:
- receiving flight-related tasks from the A2A host/client,
- using an LLM to interpret requests,
- executing flight tool calls,
- returning structured text results back through the A2A flow.

## How It Fits in the System

In the full project architecture:
- `spring-ai-a2a-client` discovers this agent via its `AgentCard`,
- the client routes flight queries here,
- this module processes the request and sends a response to the client.

## Key Components

- `SpringAiA2aFlightAgentApplication`: Spring Boot entry point
- `FlightAgentConfiguration`: A2A agent configuration (`AgentCard`, executor wiring)
- `FlightTools`: tool methods used by the agent (`getFlights`)

## Configuration

From `src/main/resources/application.properties`:
- Application name: `spring-ai-a2a-flight-agent`
- Context path: `/flights`
- Port: `8082`
- Model: `gpt-5.4-nano`
- Required env var: `OPENAI_API_KEY`

## Local Run

Set your API key in PowerShell:

```powershell
$env:OPENAI_API_KEY="your-openai-api-key"
```

Start the service:

```powershell
cd C:\Users\hamma\IdeaProjects\spring-ai-a2a\spring-ai-a2a-flight-agent
.\mvnw.cmd spring-boot:run
```

## Discovery and Access

This module is intended to be invoked through the A2A client/orchestrator. The client discovers it using the standard agent metadata endpoint under this service context path:
- `http://localhost:8082/flights/.well-known/agent-card.json`

## Notes

- Flight lookup is currently a mock implementation in `FlightTools`.
- This module is a focused domain agent and does not provide a custom user-facing REST API controller.

