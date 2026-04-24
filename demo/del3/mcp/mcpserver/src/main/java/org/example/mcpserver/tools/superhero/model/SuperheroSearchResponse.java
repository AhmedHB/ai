package org.example.mcpserver.tools.superhero.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record SuperheroSearchResponse(

        String response,

        @JsonProperty("results-for")
        String resultsFor,

        List<SuperheroResponse> results,

        // present when response="error"
        String error
) {}