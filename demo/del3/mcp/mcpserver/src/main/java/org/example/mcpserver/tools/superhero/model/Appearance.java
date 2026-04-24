package org.example.mcpserver.tools.superhero.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record Appearance(
        String gender,
        String race,
        List<String> height,
        List<String> weight,

        @JsonProperty("eye-color")
        String eyeColor,

        @JsonProperty("hair-color")
        String hairColor
) {}