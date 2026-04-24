package com.example.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Arrays;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Bean
    public CommandLineRunner runner(ChatClient.Builder builder) {
        return args -> {
            ChatClient chatClient = builder.build();
            rolePrompting2(chatClient);
        };
    }

    /**
     * Standard
     * @param chatClient
     */
    private void rolePrompting(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(0.0)
                .build();

        String travelSuggestions = chatClient
                .prompt()
                .system("""
                    I want you to act as a travel guide. I will write to you
                    about my location and you will suggest 3 places to visit near
                    me. In some cases, I will also give you the type of places I
                    will visit.
                """)
                .user("""
                    My suggestion: "I am in Amsterdam and I want to visit only museums."
                    Travel Suggestions:
                """)
                .options(chatOptions)
                .call()
                .content();

        System.out.println("Output: " + travelSuggestions);
    }

    /**
     * humorous
     * @param chatClient
     */
    private void rolePrompting2(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(0.0)
                .build();

        String travelSuggestions = chatClient
                .prompt()
                .system("""
                    I want you to act as a travel guide. I will write to you about
                    my location and you will suggest 3 places to visit near me in
                    a humorous style.
                """)
                .user("""
                    My suggestion: "I am in Amsterdam and I want to visit only museums."
                    Travel Suggestions:
                """)
                .options(chatOptions)
                .call()
                .content();

        System.out.println("Output: " + travelSuggestions);
    }
}
