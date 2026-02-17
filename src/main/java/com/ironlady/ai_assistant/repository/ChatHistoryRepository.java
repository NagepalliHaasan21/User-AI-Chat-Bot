package com.ironlady.ai_assistant.repository;

import com.ironlady.ai_assistant.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChatHistoryRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findTop10ByUserIdOrderByTimestampDesc(Long userId);

    List<ChatMessage> findTop50ByUserIdOrderByTimestampDesc(Long userId);
}
