# Spring AI A2A Weather Agent

A specialized weather domain agent for the Spring AI A2A demo. This service exposes weather capabilities to other agents/clients through the A2A protocol and uses OpenAI plus Open-Meteo data.

## Purpose

This module is responsible for:
- receiving weather-related tasks from the A2A host/client,
- using an LLM to interpret requests,
- executing weather tool calls,
- returning structured text results back through the A2A flow.

## How It Fits in the System

In the full project architecture:
- `spring-ai-a2a-client` discovers this agent via its `AgentCard`,
- the client routes weather queries here,
- this module processes the request and sends a response to the client.

## Key Components

- `SpringAiA2aWeatherAgentApplication`: Spring Boot entry point
- `WeatherAgentConfiguration`: A2A agent configuration (`AgentCard`, executor wiring)
- `WeatherTools`: tool methods used by the agent (`getTemperature`)

## Configuration

From `src/main/resources/application.properties`:
- Application name: `spring-ai-a2a-weather-agent`
- Context path: `/weather`
- Port: `8081`
- Model: `gpt-5.4-nano`
- Required env var: `OPENAI_API_KEY`

## Local Run

Set your API key in PowerShell:

```powershell
$env:OPENAI_API_KEY="your-openai-api-key"
```

Start the service:

```powershell
cd C:\Users\hamma\IdeaProjects\spring-ai-a2a\spring-ai-a2a-weather-agent
.\mvnw.cmd spring-boot:run
```

## Discovery and Access

This module is intended to be invoked through the A2A client/orchestrator. The client discovers it using the standard agent metadata endpoint under this service context path:
- `http://localhost:8081/weather/.well-known/agent-card.json`

## Notes

- Weather data lookup uses Open-Meteo.
- This module is a focused domain agent and does not provide a custom user-facing REST API controller.

