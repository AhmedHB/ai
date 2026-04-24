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
            systemPrompting2(chatClient);
        };
    }

    private void systemPrompting(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .build();

        String movieReview = chatClient
                .prompt()
                .system("""
                        Classify movie reviews as positive, neutral or negative. Only return the label in uppercase.              
                        """)
                .user("""
                        Review: "Her" is a disturbing study revealing the direction
                        humanity is headed if AI is allowed to keep evolving,
                        unchecked. It's so disturbing I couldn't watch it.
                        
                        Sentiment:
                        """)
                .options(chatOptions)
                .call()
                .content();
        System.out.println("Output: " + movieReview);
    }


    private void systemPrompting2(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(0.0)
                .build();

        MovieReviews movieReviews = chatClient
                .prompt()
                .system("""
                    You classify movie reviews as POSITIVE, NEUTRAL, or NEGATIVE.
        
                    Output RAW JSON ONLY (no Markdown, no backticks, no ``` fences, no extra text).
        
                    Schema:
                    {
                      "sentiment": "POSITIVE|NEUTRAL|NEGATIVE",
                      "name": "string (a short title for the review)"
                    }
                """)
                .user("""
                    Review: "Her" is a disturbing study revealing the direction
                    humanity is headed if AI is allowed to keep evolving,
                    unchecked. It's so disturbing I couldn't watch it.
                """)
                .options(chatOptions)
                .call()
                .entity(MovieReviews.class);

        System.out.println("Output: " + movieReviews);
    }

    private void systemPrompting3(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(0.0)
                .build();
        try {
            String raw = chatClient
                    .prompt()
                    .system("""
                                Classify movie reviews as positive, neutral or negative. Return
                                valid JSON.
                            
                                No Markdown. No backticks. No ```json fences. No extra text.
                            
                                Output RAW JSON ONLY (no Markdown, no backticks, no ``` fences, no extra text).
                            
                                Schema:
                                {
                                  "sentiment": "POSITIVE|NEUTRAL|NEGATIVE",
                                  "name": "string (a short title for the review)"
                                }                             
                            """)
                    .user("""
                                Review: "Her" is a disturbing study revealing the direction
                                humanity is headed if AI is allowed to keep evolving,
                                unchecked. It's so disturbing I couldn't watch it.
                            
                                JSON Response:
                            """)
                    .options(chatOptions)
                    .call()
                    .content();

            String cleaned = raw
                    .replaceAll("(?s)^```(?:json)?\\s*", "")
                    .replaceAll("(?s)\\s*```$", "")
                    .trim();

            System.out.println("RAW:\n" + raw);
            System.out.println("CLEANED:\n" + cleaned);

            MovieReviews movieReviews = objectMapper.readValue(cleaned, MovieReviews.class);
            System.out.println("Output: " + movieReviews);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
