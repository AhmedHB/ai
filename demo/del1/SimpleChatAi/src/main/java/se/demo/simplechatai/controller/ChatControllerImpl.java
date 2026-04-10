package se.demo.simplechatai.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import se.demo.simplechatai.dto.ChatRequest;
import se.demo.simplechatai.service.ChatService;

import java.util.Map;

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
