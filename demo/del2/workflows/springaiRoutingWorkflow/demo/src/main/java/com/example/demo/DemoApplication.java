package com.example.demo;

import com.example.demo.workflow.RoutingWorkflow;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Map;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }


    @Bean
    public CommandLineRunner commandLineRunner(ChatClient.Builder builder) {
        return args -> {
            ChatClient chatClient = builder.build();

            System.out.println("Routing Workflow:");
            String routeResponse = route(chatClient);
            System.out.println("Response: " + routeResponse);
        };
    }

    private String route(ChatClient chatClient) {
        RoutingWorkflow workflow = new RoutingWorkflow(chatClient);
        Map<String, String> routes = Map.of(
                "billing", "You are a billing specialist. Help resolve billing issues...",
                "technical", "You are a technical support engineer. Help solve technical problems...",
                "general", "You are a customer service representative. Help with general inquiries..."
        );

        String input = "My account was charged twice last week";
        return workflow.route(input, routes);
    }
}
