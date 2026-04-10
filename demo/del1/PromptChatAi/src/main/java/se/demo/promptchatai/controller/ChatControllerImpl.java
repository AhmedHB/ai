package se.demo.promptchatai.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import se.demo.promptchatai.dto.ChatRequest;
import se.demo.promptchatai.service.ChatService;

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
