package org.example.mcpserver;

import org.example.mcpserver.service.SuperHeroService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class McpserverApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpserverApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider superHeroToolsCallbackProvider(SuperHeroService superHeroService) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(superHeroService)
                .build();
    }
}
