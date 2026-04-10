package se.demo.simplechatai.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.demo.simplechatai.dto.ChatRequest;

import java.util.Map;

@CrossOrigin
@RequestMapping("/api")
public interface ChatController {
    @PostMapping(
            value = "/chat",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    ResponseEntity<String> getChatResponse(
            @RequestBody ChatRequest requestDTO
    );
}
