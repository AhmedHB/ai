package com.example.demo;

import com.example.demo.workflow.ChainWorkflow;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(ChatClient.Builder builder) {
        return args -> {
            ChatClient chatClient = builder.build();
            System.out.println("Chain Workflow:");
            String response = chain(
                    "What is 2+2?",
                    new String[]{
                            "Think through it.",
                            "Validate if the results is scientifically presented.",
                            "Share only the output as number."
                    },
                    chatClient);
            System.out.println("\nResponse:\n" + response);
        };
    }

    private String chain(String userInput, String[] systemPrompts, ChatClient chatClient) {
        return new ChainWorkflow(chatClient)
                .chain(
                        userInput,
                        systemPrompts
                );
    }
}
