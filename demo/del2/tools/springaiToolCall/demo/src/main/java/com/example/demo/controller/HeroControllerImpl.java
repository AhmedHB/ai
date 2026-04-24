package com.example.demo.controller;

import com.example.demo.tools.superhero.SuperHeroTools;
import com.example.demo.tools.superhero.model.SuperheroResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HeroControllerImpl implements HeroController {

    private final SuperHeroTools myTools;

    public HeroControllerImpl(SuperHeroTools myTools) {
        this.myTools = myTools;
    }

    public ResponseEntity<List<SuperheroResponse>> search(@RequestParam String name) {
        return ResponseEntity.status(HttpStatus.OK).body(myTools.searchHero(name));
    }

    public ResponseEntity<SuperheroResponse> getById(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.OK).body(myTools.getHeroInformation(id));
    }
}