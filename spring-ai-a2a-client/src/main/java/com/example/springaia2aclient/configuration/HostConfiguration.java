package com.example.springaia2aclient.configuration;

import com.example.springaia2aclient.service.RemoteAgentConnections;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HostConfiguration {
    @Bean
    public ChatClient routingChatClient(ChatClient.Builder chatClientBuilder,
                                        RemoteAgentConnections remoteAgentConnections) {

        String systemPrompt = """
           You coordinate tasks across specialized agents.
           Available agents:
           %s
           Use the sendMessage tool to delegate tasks to the appropriate agent.
           """.formatted(remoteAgentConnections.getAgentDescriptions());

        return chatClientBuilder
                .defaultSystem(systemPrompt)
                .defaultTools(remoteAgentConnections)  // Register as Spring AI tool
                .build();
    }
}
