package com.ironlady.ai_assistant.controller;

import com.ironlady.ai_assistant.dto.ChatRequest;
import com.ironlady.ai_assistant.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")   // allow all during development
public class ChatController {

    private final ChatService chatService;

    // -------------------------------
    // POST endpoint (Postman / Frontend JSON)
    // -------------------------------
    @PostMapping("/test")
    public String chat(@RequestBody ChatRequest request) {
        return chatService.process(request);
    }

    // -------------------------------
    // GET endpoint (Browser testing)
    // Example:
    // http://localhost:8080/api/chat/ask?message=pricing
    // -------------------------------
    @GetMapping("/ask")
    public String ask(@RequestParam String message) {

        ChatRequest request = new ChatRequest();
        request.setUserId(1L);
        request.setMessage(message);

        return chatService.process(request);
    }

    // Health check
    @GetMapping("/health")
    public String health() {
        return "Chat API Running";
    }
}
