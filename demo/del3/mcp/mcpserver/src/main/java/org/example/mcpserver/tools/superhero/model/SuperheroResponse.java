package org.example.mcpserver.tools.superhero.model;

public record SuperheroResponse(
        String response,
        String id,
        String name,
        Powerstats powerstats,
        Biography biography,
        Appearance appearance,
        Work work,
        Connections connections,
        Image image
) {}