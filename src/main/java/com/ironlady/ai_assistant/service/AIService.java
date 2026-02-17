package com.ironlady.ai_assistant.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.*;

@Service
@RequiredArgsConstructor
public class AIService {

    @Value("${ai.openai.api-key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String askAI(Long userId, String userMessage) {

    try {

        String url = "https://api.openai.com/v1/chat/completions";

        HttpHeaders headers = new HttpHeaders();
        if (apiKey != null) {
            String nonNullKey = apiKey == null ? "" : apiKey;
            if (!nonNullKey.isEmpty()) {
                headers.setBearerAuth(nonNullKey);
            }
        }
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("model", "gpt-4-mini");

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system",
                "content", "You are Iron Lady's assistant. Only answer about programs, support, or services."));
        messages.add(Map.of("role", "user", "content", userMessage));

        body.put("messages", messages);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        @SuppressWarnings("unchecked")
        ResponseEntity<Map<String, Object>> response = (ResponseEntity<Map<String, Object>>) (ResponseEntity<?>) restTemplate.postForEntity(url, entity, Map.class);

        @SuppressWarnings({"unchecked", "null"})
        List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
        @SuppressWarnings("unchecked")
        Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");

        return message.get("content").toString();

    } catch (Exception e) {
        return "AI service is temporarily unavailable. Please try again later.";
    }
}

}
