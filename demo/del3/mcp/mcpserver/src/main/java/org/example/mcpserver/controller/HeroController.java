package org.example.mcpserver.controller;

import org.example.mcpserver.tools.superhero.model.SuperheroResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SuppressWarnings({"checkstyle:Indentation", "checkstyle:MissingJavadocType"})
@CrossOrigin
@RequestMapping("/api")
public interface HeroController {
    @GetMapping(
            value = "/search",
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    ResponseEntity<List<SuperheroResponse>> search(
            @RequestParam String name
    );

    @GetMapping(
            value = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    ResponseEntity<SuperheroResponse> getById(
            @PathVariable int id
    );
}
