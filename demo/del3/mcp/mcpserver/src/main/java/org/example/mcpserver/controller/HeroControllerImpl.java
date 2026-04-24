package org.example.mcpserver.controller;

import org.example.mcpserver.service.SuperHeroService;
import org.example.mcpserver.tools.superhero.model.SuperheroResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HeroControllerImpl implements HeroController {

    private final SuperHeroService superHeroService;

    public HeroControllerImpl(SuperHeroService superHeroService) {
        this.superHeroService = superHeroService;
    }

    public ResponseEntity<List<SuperheroResponse>> search(@RequestParam String name) {
        return ResponseEntity.status(HttpStatus.OK).body(superHeroService.searchHero(name));
    }

    public ResponseEntity<SuperheroResponse> getById(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.OK).body(superHeroService.getHeroInformation(id));
    }
}