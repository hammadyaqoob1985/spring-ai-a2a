package com.example.springaia2ahotelagent.configuration;

import com.example.springaia2ahotelagent.service.HotelTools;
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
public class HotelAgentConfiguration {

    @Bean
    public AgentCard agentCard(@Value("${server.port:8080}") int port,
                               @Value("${server.servlet.context-path:/}") String contextPath) {
        // This AgentCard is automatically exposed at /.well-known/agent-card.json
        // Other agents discover this agent's capabilities through this endpoint
        return new AgentCard.Builder()
                .name("Hotel Agent")
                .description("Provides hotel information for city")
                .url("http://localhost:" + port + contextPath + "/")
                .version("1.0.0")
                .capabilities(new AgentCapabilities.Builder().streaming(false).build())
                .defaultInputModes(List.of("text"))
                .defaultOutputModes(List.of("text"))
                .skills(List.of(new AgentSkill.Builder()
                        .id("hotels_search")
                        .name("Search hotels")
                        .description("Get hotel from a source city")
                        .tags(List.of("hotels"))
                        .examples(List.of("What hotels can I stay in in London?"))
                        .build()))
                .protocolVersion("0.3.0")
                .build();
    }

    @Bean
    public AgentExecutor agentExecutor(ChatClient.Builder chatClientBuilder, HotelTools hotelTools) {

        ChatClient chatClient = chatClientBuilder.clone()
                .defaultSystem("You are a hotel assistant. Use the hotel tool to return relevant hotel information.")
                .defaultTools(hotelTools)  // Register Spring AI tools
                .build();

        return new DefaultAgentExecutor(chatClient, (chat, requestContext) -> {
            String userMessage = DefaultAgentExecutor.extractTextFromMessage(requestContext.getMessage());
            return chat.prompt().user(userMessage).call().content();
        });
    }
}

