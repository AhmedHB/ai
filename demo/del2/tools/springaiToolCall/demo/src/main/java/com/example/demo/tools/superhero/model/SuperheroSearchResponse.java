package com.example.demo.tools.superhero.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SuperheroSearchResponse {
    private String response;

    @JsonProperty("results-for")
    private String resultsFor;

    private List<SuperheroResponse> results;

    private String error; // present when response="error"
}
