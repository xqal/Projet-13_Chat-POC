package com.yourcaryourway.repository;

import com.yourcaryourway.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findBySessionIdOrderBySendAtAsc(Long sessionId);
}
