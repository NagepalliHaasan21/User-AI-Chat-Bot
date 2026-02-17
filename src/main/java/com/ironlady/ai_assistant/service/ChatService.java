package com.ironlady.ai_assistant.service;

import com.ironlady.ai_assistant.dto.ChatRequest;
import com.ironlady.ai_assistant.entity.ChatMessage;
import com.ironlady.ai_assistant.repository.ChatHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final BotEngineService botEngineService;
    private final ChatHistoryRepository chatRepo;

    public String process(ChatRequest req) {

        // Save USER message
        ChatMessage userMsg = ChatMessage.builder()
                .userId(req.getUserId())
                .sender("USER")
                .message(req.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        if (userMsg != null) {
            chatRepo.save(userMsg);
        }

        // Generate BOT reply
        String reply = botEngineService.generateReply(req.getUserId(), req.getMessage());

        // Save BOT reply
        ChatMessage botMsg = ChatMessage.builder()
                .userId(req.getUserId())
                .sender("BOT")
                .message(reply)
                .timestamp(LocalDateTime.now())
                .build();

        if (botMsg != null) {
            chatRepo.save(botMsg);
        }

        return reply;
    }
}
