package se.demo.ragchatai.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import se.demo.ragchatai.dto.ChatRequest;
import se.demo.ragchatai.service.ChatService;

/*
 Implementerar chatt-API:t genom att delegera logiken till servicelagret.
 */
@RestController
public class ChatControllerImpl implements ChatController {
    private final ChatService chatService;

    /*
     Skapar kontrollern med den chatttjänst som används i applikationen.
     */
    public ChatControllerImpl(ChatService chatService) {
        this.chatService = chatService;
    }

    /*
     Skickar vidare användarens meddelande till tjänsten och returnerar svaret.
     */
    @Override
    public ResponseEntity<String> getChatResponse(ChatRequest requestDTO) {
        String responseMessage = chatService.processChatRequest(requestDTO);
        return ResponseEntity.ok(responseMessage);
    }
}
