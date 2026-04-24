package com.example.demo;

import com.example.demo.tools.superhero.SuperHeroTools;
import com.example.demo.tools.weatherdata.WeatherDataTools;
import org.springframework.ai.chat.client.ChatClient;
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
    public CommandLineRunner runner(ChatClient.Builder builder,
                                    SuperHeroTools superHeroTools,
                                    WeatherDataTools weatherDataTools) {
        return args -> {

            ChatClient chatClient = builder.build();

            // Superhero
            // --- Search ---
            String response1 = chatClient.prompt()
                    .system("""
                        You have access to superhero tools.
                        For name lookups, you MUST call the search tool (searchHero).
                        Return only a short list: name + id for the top matches.
                        """)
                    .user("Search for heroes matching the phrase: batman")
                    .tools(superHeroTools)
                    .call()
                    .content();

            System.out.println("Question1:\n" + response1);

            // --- ID lookup ---
            String response2 = chatClient.prompt()
                    .system("""
                        You have access to superhero tools.
                        If an id is provided, you MUST call the id tool (getHeroInformation) with that integer id.
                        Do NOT call the search tool when id is present.
                        """)
                    .user("Get hero information for id=69 and summarize it in 3 bullet points.")
                    .tools(superHeroTools)
                    .call()
                    .content();

            System.out.println("\n\nQuestion2:\n" + response2);
            /*
            // Weather data
            // Signup https://home.openweathermap.org/users/sign_up
            // Current date
            String response3 = chatClient.prompt("what is the day today?")
                    .tools(weatherDataTools)
                    .call()
                    .content();

            System.out.println("\n\nQuestion3:\n" + response3);

            // Tomorrow date
            String response4 = chatClient.prompt("what day is tomorrow?")
                    .tools(weatherDataTools)
                    .call()
                    .content();

            System.out.println("\n\nQuestion4:\n" + response4);

            // Set alarm
            String response5 = chatClient.prompt("what is the day today and Can you set an alarm 10 minutes from now?")
                    .tools(weatherDataTools)
                    .call()
                    .content();

            System.out.println("\n\nQuestion5:\n" + response5);

            // What is the weather
            String response6 = chatClient.prompt("How is the weather today at lat and long of 59.3630° N, 17.8730° E?")
                    .tools(weatherDataTools)
                    .call()
                    .content();

            System.out.println("\n\nQuestion6:\n" + response6);
            */
        };
    }
}
