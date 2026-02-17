package com.ironlady.ai_assistant.controller;

import com.ironlady.ai_assistant.repository.TicketRepository;
import com.ironlady.ai_assistant.repository.ChatHistoryRepository;
import com.ironlady.ai_assistant.entity.Ticket;
import com.ironlady.ai_assistant.entity.ChatMessage;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final TicketRepository ticketRepo;
    private final ChatHistoryRepository chatRepo;

    @GetMapping("/tickets")
    public List<Ticket> getAllTickets() {
        return ticketRepo.findAll();
    }

    @PutMapping("/tickets/{id}/close")
    public String closeTicket(@PathVariable Long id) {
        @SuppressWarnings("null")
        Ticket t = ticketRepo.findById(id).orElseThrow(() -> new RuntimeException("Ticket not found"));
        t.setStatus("CLOSED");
        ticketRepo.save(t);
        return "Ticket closed";
    }

    @GetMapping("/chats/{userId}")
    public List<ChatMessage> getUserChats(@PathVariable Long userId) {
        return chatRepo.findTop50ByUserIdOrderByTimestampDesc(userId);
    }
}
