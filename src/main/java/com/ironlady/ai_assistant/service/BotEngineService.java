package com.ironlady.ai_assistant.service;

import com.ironlady.ai_assistant.model.IntentType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BotEngineService {

    private final IntentDetectionService intentService;
    private final RecommendationService recommendationService;
    private final TicketService ticketService;

    public String generateReply(Long userId, String message) {

        IntentType intent = intentService.detectIntent(message);

        switch (intent) {

            case PRICING:
                return "Our programs start from ₹9,999. EMI options are available. Would you like more details?";

            case PROGRAM_INFO:
                return "We offer Beginner, Intermediate, and Advanced programs. Tell me your experience level.";

            case PROGRAM_RECOMMENDATION:
                return recommendationService.recommendProgram(message);

            case SUPPORT:
                return ticketService.createTicket(userId, message);

            case GREETING:
                return "Hello! How can I assist you with Iron Lady programs today?";

            case TESTIMONIALS:
                return "Check out our student success stories and testimonials on our website! Many students have transformed their careers with Iron Lady programs.";

            case ENROLLMENT:
                return "Great! To enroll, visit our website or contact our team. Which program are you interested in?";

            case UNKNOWN:
            default:
                return "I'm not sure I understood that. You can ask about programs, pricing, testimonials, or support.";
        }
    }
}
