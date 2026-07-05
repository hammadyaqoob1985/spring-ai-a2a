# Spring AI A2A Client

The `spring-ai-a2a-client` module is the orchestration entry point for this multi-agent demo. It receives user requests, decides which specialized agent should handle each task, and delegates work using the A2A protocol.

## Purpose

This module is responsible for:
- exposing a user-facing API for chat-style requests,
- discovering remote domain agents at startup,
- routing tasks to the best agent using an LLM + tool-calling,
- returning the final response to the caller.

## How It Fits in the System

In the overall architecture:
- this client receives requests from users/apps,
- it discovers weather, flight, and hotel agents via their `AgentCard` endpoints,
- it uses `sendMessage` tool calls to delegate work over A2A,
- it aggregates and returns responses.

## Key Components

- `SpringAiA2aClientApplication`: Spring Boot entry point
- `RoutingController`: HTTP endpoints (`POST /client/chat`, `GET /client/health`)
- `HostConfiguration`: builds the routing `ChatClient` with system prompt + tools
- `RemoteAgentConnections`: discovers remote agents and implements A2A delegation (`sendMessage`)

## Configuration

From `src/main/resources/application.properties`:
- Application name: `spring-ai-a2a-client`
- Context path: `/client`
- Port: `8080`
- Model: `gpt-5.4-nano`
- Required env var: `OPENAI_API_KEY`
- Agent URLs:
  - `http://localhost:8081/weather/`
  - `http://localhost:8082/flights/`
  - `http://localhost:8083/hotels/`

## API Endpoints

- `POST /client/chat`
  - Body: plain text message
  - Returns: plain text response from the orchestrated agent flow
- `GET /client/health`
  - Returns: `OK`

## Local Run

Set your API key in PowerShell:

```powershell
$env:OPENAI_API_KEY="your-openai-api-key"
```

Start the client:

```powershell
cd C:\Users\hamma\IdeaProjects\spring-ai-a2a\spring-ai-a2a-client
.\mvnw.cmd spring-boot:run
```

Run tests:

```powershell
cd C:\Users\hamma\IdeaProjects\spring-ai-a2a\spring-ai-a2a-client
.\mvnw.cmd test
```

## Example Request

```powershell
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/client/chat" -Body "Find me a hotel in Berlin" -ContentType "text/plain"
```

## Notes

- This module expects the remote agent services to be reachable at the configured URLs.
- Error responses from agent delegation are currently returned as plain text messages.

