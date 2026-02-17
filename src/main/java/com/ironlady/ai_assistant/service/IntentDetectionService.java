package com.ironlady.ai_assistant.service;

import com.ironlady.ai_assistant.model.IntentType;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IntentDetectionService {

    @Value("${ai.openai.api-key:}")
    private String apiKey; // optional

    public IntentType detectIntent(String message) {

    String msg = message.toLowerCase();

    // PROGRAM RECOMMENDATION (check experience level first)
    if (msg.matches(".*\\b(beginner|intermediate|advanced|expert|novice)\\b.*"))
        return IntentType.PROGRAM_RECOMMENDATION;

    // PROGRAM RECOMMENDATION (check explicit recommendations)
    if (msg.matches(".*\\b(recommend|suggest|best for|which should)\\b.*"))
        return IntentType.PROGRAM_RECOMMENDATION;

    // PRICING (includes EMI, installment options)
    if (msg.matches(".*\\b(price|pricing|cost|fee|charges|how much|emi|installment|payment)\\b.*"))
        return IntentType.PRICING;

    // TESTIMONIALS/REVIEWS
    if (msg.matches(".*\\b(testimonials?|reviews?|ratings?|feedback|success stories|student)\\b.*"))
        return IntentType.TESTIMONIALS;

    // ENROLLMENT
    if (msg.matches(".*\\b(enroll|enrolment|register|registration|join|signup|sign up)\\b.*"))
        return IntentType.ENROLLMENT;

    // SUPPORT
    if (msg.matches(".*\\b(help|issue|problem|error|support|login)\\b.*"))
        return IntentType.SUPPORT;

    // PROGRAM INFO (handles singular and plural forms)
    if (msg.matches(".*\\b(programs?|courses?|details|syllabus|duration|timing|available)\\b.*"))
        return IntentType.PROGRAM_INFO;

    // GREETING
    if (msg.matches(".*\\b(hi|hello|hey)\\b.*"))
        return IntentType.GREETING;

    return IntentType.UNKNOWN;
}




}
