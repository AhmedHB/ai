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
            stepBackPrompting(chatClient);
        };
    }

    /**
     * When you want more comprenhensive and thoughtful responses rather than immedieate answers
     * @param chatClient
     */
    private void stepBackPrompting(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(0.0)
                .build();

        // First get high-level concepts
        String stepBack = chatClient
                .prompt("""
                    Based on popular first-person shooter action games, what are
                    5 fictional key settings that contribute to a challenging and
                    engaging level storyline in a first-person shooter video game?
                    """)
                .options(chatOptions)
                .call()
                .content();

        // Then use those concepts in the main task
        String story = chatClient
                .prompt()
                .user(u ->
                        u.text("""
                            Write a one paragraph storyline for a new level of a first-
                            person shooter video game that is challenging and engaging.
        
                            Context: {step-back}
                        """)
                        .param("step-back", stepBack)
                )
                .options(chatOptions)
                .call()
                .content();
        System.out.println("Output: " + story);
    }

}
