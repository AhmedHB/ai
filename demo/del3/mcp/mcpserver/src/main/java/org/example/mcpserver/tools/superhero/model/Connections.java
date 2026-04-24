package org.example.mcpserver.tools.superhero.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Connections(

        @JsonProperty("group-affiliation")
        String groupAffiliation,

        String relatives
) {}