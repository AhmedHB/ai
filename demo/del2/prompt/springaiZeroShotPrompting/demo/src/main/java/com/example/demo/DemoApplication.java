package com.example.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(ChatClient.Builder builder) {
        return args -> {
            ChatClient chatClient = builder.build();
            zeroShotPrompting(chatClient);
        };
    }

    private void zeroShotPrompting(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .build();

        String result = chatClient
                .prompt("""
                        Classify movie reviews as POSITIVE, NEUTRAL or NEGATIVE.
                        Review: "Her" is a disturbing study revealing the direction
                        humanity is headed if AI is allowed to keep evolving,
                        unchecked. I wish there were more movies like this masterpiece.
                        Sentiment:
                        """)
                .options(chatOptions)

                .call()
                .content();
        System.out.println("Result: " + result);
    }
}
