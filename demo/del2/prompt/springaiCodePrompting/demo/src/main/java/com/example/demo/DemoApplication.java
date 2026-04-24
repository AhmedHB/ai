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

            //codePrompting(chatClient);
            promptExplaining(chatClient);
            //promptTranslate(chatClient);
        };
    }

    private void codePrompting(ChatClient chatClient) {
        String bashScript = chatClient
                .prompt("""
                    Write a code snippet in java, which asks for a folder name.
                    Then it takes the contents of the folder and renames all the
                    files inside by prepending the name draft to the file name.
                    """)
                .options(ChatOptions.builder()
                        .temperature(0.1)  // Low temperature for deterministic code
                        .build())
                .call()
                .content();
        System.out.println("java Script: " + bashScript);
    }

    private void promptExplaining(ChatClient chatClient) {
        String code = """
            #!/bin/bash
            echo "Enter the folder name: "
            read folder_name
            if [ ! -d "$folder_name" ]; then
            echo "Folder does not exist."
            exit 1
            fi
            files=( "$folder_name"/* )
            for file in "${files[@]}"; do
            new_file_name="draft_$(basename "$file")"
            mv "$file" "$new_file_name"
            done
            echo "Files renamed successfully."
            """;

        String explanation = chatClient
                .prompt()
                .user(u -> u.text("""
                    Explain to me the below Bash code:
                    ```
                    {code}
                    ```
                    """).param("code", code))
                .call()
                .content();
        System.out.println("Code Explanation: " + explanation);
    }

    private void promptTranslate(ChatClient chatClient) {
        String bashCode = """
            #!/bin/bash
            echo "Enter the folder name: "
            read folder_name
            if [ ! -d "$folder_name" ]; then
            echo "Folder does not exist."
            exit 1
            fi
            files=( "$folder_name"/* )
            for file in "${files[@]}"; do
            new_file_name="draft_$(basename "$file")"
            mv "$file" "$new_file_name"
            done
            echo "Files renamed successfully."
            """;

        String pythonCode = chatClient
                .prompt()
                .user(u -> u.text("""
                    Translate the below Bash code to a Python snippet:                        
                    {code}                        
                    """).param("code", bashCode))
                .call()
                .content();
        System.out.println("Python Code: " + pythonCode);
    }
}
