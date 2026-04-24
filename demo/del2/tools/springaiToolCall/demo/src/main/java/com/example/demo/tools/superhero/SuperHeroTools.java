package com.example.demo.tools.superhero;

import com.example.demo.tools.superhero.model.SuperheroResponse;
import com.example.demo.tools.superhero.model.SuperheroSearchResponse;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class SuperHeroTools {
    @Value("${app.integration.super-hero.api-key}")
    private String apiKey;

    @Value("${app.integration.super-hero.base-url}")
    private String url;

    private final RestClient restClient;

    @Autowired
    public SuperHeroTools(@Qualifier( "SuperHeroToolsConfig") RestClient restClient) {
        this.restClient = restClient;
    }

    @Tool(description = "Search information about hero or heroes using phrase")
    public List<SuperheroResponse> searchHero(String phrase) {
        System.out.println("Search information about hero with provided phrase");
        System.out.println("Phrase: " + phrase);
        System.out.println("API Key: " + apiKey);
        SuperheroSearchResponse resp = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/{apiKey}/search/{phrase}")
                        .build(apiKey, phrase))
                .retrieve()
                .onStatus(status -> status.isError(), (req, res) -> {
                    String body = new String(res.getBody().readAllBytes());
                    throw new IllegalStateException("Upstream status=" + res.getStatusCode()
                            + ", contentType=" + res.getHeaders().getContentType()
                            + ", body=" + body);
                })
                .body(SuperheroSearchResponse.class);

        if (resp == null) return List.of();
        if (!"success".equalsIgnoreCase(resp.getResponse())) return List.of();
        return resp.getResults() != null ? resp.getResults() : List.of();
    }

    @Tool(description = "Get information about a specific hero using id")
    public SuperheroResponse getHeroInformation(Integer id) {
        System.out.println("Get information about a specific hero using id");
        System.out.println("Id: " + id);
        System.out.println("API Key: " + apiKey);
        if (id == null) {
            throw new IllegalArgumentException("id is required and must be a number (e.g., 69).");
        }

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/{apiKey}/{id}")
                        .build(apiKey, id))
                .retrieve()
                .onStatus(status -> status.isError(), (req, res) -> {
                    String body = new String(res.getBody().readAllBytes());
                    throw new IllegalStateException("Upstream status=" + res.getStatusCode()
                            + ", contentType=" + res.getHeaders().getContentType()
                            + ", body=" + body);
                })
                .body(SuperheroResponse.class);
    }
}
