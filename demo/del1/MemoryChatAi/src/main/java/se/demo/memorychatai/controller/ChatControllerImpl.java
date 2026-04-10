package se.demo.memorychatai.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import se.demo.memorychatai.dto.ChatRequest;
import se.demo.memorychatai.service.ChatService;

/**
 * Handles incoming chat requests and delegates response generation to the service layer.
 */
@RestController
public class ChatControllerImpl implements ChatController {
    private final ChatService chatService;

    public ChatControllerImpl(ChatService chatService) {
        this.chatService = chatService;
    }

    @Override
    public ResponseEntity<String> getChatResponse(ChatRequest requestDTO) {
        String responseMessage = chatService.processChatRequest(requestDTO);
        return ResponseEntity.ok(responseMessage);
    }
}
