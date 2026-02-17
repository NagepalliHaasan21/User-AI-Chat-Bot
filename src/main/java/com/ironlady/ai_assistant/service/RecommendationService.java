package com.ironlady.ai_assistant.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RecommendationService {



    public String recommendProgram(String message) {

        String msg = message.toLowerCase();

        if (msg.contains("beginner") || msg.contains("new") || msg.contains("start"))
            return "I recommend the Beginner Program. It covers fundamentals step-by-step.";

        if (msg.contains("intermediate") || msg.contains("some experience"))
            return "The Intermediate Program is best to level up your existing skills.";

        if (msg.contains("advanced") || msg.contains("expert"))
            return "You should join the Advanced Program for deep technical mastery.";

        return "Tell me your experience level: Beginner, Intermediate, or Advanced?";
    }

}
