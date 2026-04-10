package se.demo.ragchatai.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.demo.ragchatai.dto.ChatRequest;

/*
 Definierar REST-kontraktet för att skicka chattfrågor till backend.
 */
@CrossOrigin
@RequestMapping("/api")
public interface ChatController {
    /*
     Tar emot en chattfråga och returnerar det genererade svaret.
     */
    @PostMapping(
            value = "/chat",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    ResponseEntity<String> getChatResponse(
            @RequestBody ChatRequest requestDTO
    );
}
