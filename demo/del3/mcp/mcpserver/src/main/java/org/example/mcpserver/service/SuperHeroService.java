package org.example.mcpserver.service;

import org.example.mcpserver.tools.superhero.SuperHeroApiClient;
import org.example.mcpserver.tools.superhero.model.SuperheroResponse;
import org.example.mcpserver.tools.superhero.model.SuperheroSearchResponse;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SuperHeroService {

    private final SuperHeroApiClient client;

    public SuperHeroService(SuperHeroApiClient client) {
        this.client = client;
    }
    @Tool(name = "superhero_search", description = "Search superheroes by a phrase and return a list of matches.")
    public List<SuperheroResponse> searchHero(String phrase) {
        SuperheroSearchResponse resp = client.searchHero(phrase);
        if (resp == null) return List.of();
        if (!"success".equalsIgnoreCase(resp.response())) return List.of();
        return resp.results() != null ? resp.results() : List.of();
    }

    @Tool(name = "superhero_get", description = "Get detailed superhero information by id.")
    public SuperheroResponse getHeroInformation(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("id is required and must be a number (e.g., 69).");
        }
        return client.getById(id);
    }
}
