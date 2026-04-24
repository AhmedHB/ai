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
            //String response = chatClient.prompt("Tell me a joke").call().content();
            //System.out.println(response);
            valueControlPrompting(chatClient);
        };
    }

    private void valueControlPrompting(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .build();

        String result = chatClient.prompt("A short poem on life of ducks in space.")
                .options(chatOptions)
                .call()
                .content();
        System.out.println("Result: " + result);
    }
}
