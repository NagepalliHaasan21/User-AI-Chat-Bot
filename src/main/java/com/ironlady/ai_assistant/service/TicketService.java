package com.ironlady.ai_assistant.service;

import com.ironlady.ai_assistant.entity.Ticket;
import com.ironlady.ai_assistant.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepo;

    public String createTicket(Long userId, String message) {

        Ticket ticket = Ticket.builder()
                .userId(userId)
                .description(message)
                .issueType("GENERAL_SUPPORT")
                .status("OPEN")
                .createdAt(LocalDateTime.now())
                .build();

        if (ticket != null) {
            ticketRepo.save(ticket);
        }

        return "Support ticket created. Our team will contact you soon.";
    }
}
