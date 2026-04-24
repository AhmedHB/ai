package org.example.mcpserver.tools.superhero;

import org.example.mcpserver.tools.superhero.model.SuperheroResponse;
import org.example.mcpserver.tools.superhero.model.SuperheroSearchResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class SuperHeroApiClient {
    private static final Logger LOG =
            LoggerFactory.getLogger(SuperHeroApiClient.class);


    @Value("${app.integration.super-hero.api-key}")
    private String apiKey;

    @Value("${app.integration.super-hero.base-url}")
    private String url;

    private final RestClient restClient;

    @Autowired
    public SuperHeroApiClient(@Qualifier( "SuperHeroToolsConfig") RestClient restClient) {
        this.restClient = restClient;
    }

    //@Tool(name = "superhero_search", description = "Search superheroes by a phrase and return a list of matches.")
    public SuperheroSearchResponse searchHero(String phrase) {
        LOG.info("Search information about hero with provided phrase");
        LOG.info("Phrase: " + phrase);
        //LOG.info("API Key: " + apiKey);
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

        return resp;
    }
    //@Tool(name = "superhero_get", description = "Get detailed superhero information by id.")
    public SuperheroResponse getById(Integer id) {
        LOG.info("Get information about a specific hero using id");
        LOG.info("Id: " + id);
        //LOG.info("API Key: " + apiKey);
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
