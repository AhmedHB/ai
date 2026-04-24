package org.example.mcpserver.tools.superhero.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record Biography(

        @JsonProperty("full-name")
        String fullName,

        @JsonProperty("alter-egos")
        String alterEgos,

        List<String> aliases,

        @JsonProperty("place-of-birth")
        String placeOfBirth,

        @JsonProperty("first-appearance")
        String firstAppearance,

        String publisher,
        String alignment
) {}