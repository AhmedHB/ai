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
            //chainOfThoughtZeroShotPrompting(chatClient);

            chainOfThoughtSingleShotPrompting(chatClient);
        };
    }

    /**
     * @param chatClient
     */
    private void chainOfThoughtZeroShotPrompting(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(1.0)
                .build();

        String output = chatClient
                .prompt("""
                    When I was 3 years old, my partner was 3 times my age. Now,
                    I am 20 years old. How old is my partner?

                    Let's think step by step.
                """)
                .options(chatOptions)
                .call()
                .content();

        System.out.println("Output: " + output);
    }

    /**
     * @param chatClient
     */
    private void chainOfThoughtSingleShotPrompting(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(1.0)
                .build();

        String output = chatClient
                .prompt("""
                    Q: When my brother was 2 years old, I was double his age. Now
                    I am 40 years old. How old is my brother? Let's think step
                    by step.
                    A: When my brother was 2 years, I was 2 * 2 = 4 years old.
                    That's an age difference of 2 years and I am older. Now I am 40
                    years old, so my brother is 40 - 2 = 38 years old. The answer
                    is 38.
                    Q: When I was 3 years old, my partner was 3 times my age. Now,
                    I am 20 years old. How old is my partner? Let's think step
                    by step.
                    A:
                    """)
                .options(chatOptions)
                .call()
                .content();
        System.out.println("Output: " + output);
    }
}
