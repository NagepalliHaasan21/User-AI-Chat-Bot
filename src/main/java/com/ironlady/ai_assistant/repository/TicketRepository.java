package com.ironlady.ai_assistant.repository;

import com.ironlady.ai_assistant.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {}
