package com.example.springaia2aflightagent.configuration;

import com.example.springaia2aflightagent.service.FlightTools;
import io.a2a.server.agentexecution.AgentExecutor;
import io.a2a.spec.AgentCapabilities;
import io.a2a.spec.AgentCard;
import io.a2a.spec.AgentSkill;
import org.springaicommunity.a2a.server.executor.DefaultAgentExecutor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class FlightAgentConfiguration {

    @Bean
    public AgentCard agentCard(@Value("${server.port:8080}") int port,
                               @Value("${server.servlet.context-path:/}") String contextPath) {
        // This AgentCard is automatically exposed at /.well-known/agent-card.json
        // Other agents discover this agent's capabilities through this endpoint
        return new AgentCard.Builder()
                .name("Flight Agent")
                .description("Provides flight information for cities")
                .url("http://localhost:" + port + contextPath + "/")
                .version("1.0.0")
                .capabilities(new AgentCapabilities.Builder().streaming(false).build())
                .defaultInputModes(List.of("text"))
                .defaultOutputModes(List.of("text"))
                .skills(List.of(new AgentSkill.Builder()
                        .id("flight_search")
                        .name("Search flights")
                        .description("Get flights from a source city to a destination city")
                        .tags(List.of("flights"))
                        .examples(List.of("What flights from London to Paris?"))
                        .build()))
                .protocolVersion("0.3.0")
                .build();
    }

    @Bean
    public AgentExecutor agentExecutor(ChatClient.Builder chatClientBuilder, FlightTools flightTools) {

        ChatClient chatClient = chatClientBuilder.clone()
                .defaultSystem("You are a flight assistant. Use the flight tool to return relevant flight information.")
                .defaultTools(flightTools)  // Register Spring AI tools
                .build();

        return new DefaultAgentExecutor(chatClient, (chat, requestContext) -> {
            String userMessage = DefaultAgentExecutor.extractTextFromMessage(requestContext.getMessage());
            return chat.prompt().user(userMessage).call().content();
        });
    }
}

