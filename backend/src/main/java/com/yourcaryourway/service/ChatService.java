package com.yourcaryourway.service;

import org.springframework.stereotype.Service;

import com.yourcaryourway.model.ChatMessage;
import com.yourcaryourway.model.ChatSession;
import com.yourcaryourway.repository.ChatMessageRepository;
import com.yourcaryourway.repository.ChatSessionRepository;
import com.yourcaryourway.dto.ChatSessionResponse;
import com.yourcaryourway.dto.CreateSessionRequest;
import com.yourcaryourway.dto.SendMessageRequest;

import java.time.LocalDateTime;
import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatSessionRepository chatSessionRepository;
    private final ChatMessageRepository chatMessageRepository;


    public ChatSessionResponse createSession(CreateSessionRequest request) {
        ChatSession session = ChatSession.builder()
            .userId(request.userId())
            .status("OUVERTE")
            .createdAt(LocalDateTime.now())
            .build();
            
        ChatSession savedSession = chatSessionRepository.save(session);
        return new ChatSessionResponse(
            savedSession.getId(),
            savedSession.getUserId(),
            savedSession.getStatus(),
            savedSession.getCreatedAt().toString()
        );
    }

    public List<ChatSessionResponse> getAllSessions() {
        return chatSessionRepository.findAll().stream()
            .map(session -> new ChatSessionResponse(
                session.getId(),
                session.getUserId(),
                session.getStatus(),
                session.getCreatedAt().toString()
            ))
            .toList();
    }

    public List<ChatSessionResponse> getSessionsByUserId(String userId) {
        return chatSessionRepository.findByUserId(userId).stream()
            .map(session -> new ChatSessionResponse(
                session.getId(),
                session.getUserId(),
                session.getStatus(),
                session.getCreatedAt().toString()
            ))
            .toList();
    }
    
    public List<ChatMessage> getMessagesBySessionId(Long sessionId) {
        return chatMessageRepository.findBySessionIdOrderBySendAtAsc(sessionId);
    }

    public ChatMessage saveMessage(Long sessionId, SendMessageRequest request) {

        ChatSession session = chatSessionRepository.findById(sessionId).orElseThrow();

        ChatMessage message = ChatMessage.builder()
            .session(session)
            .content(request.content())
            .sender(request.sender())
            .sendAt(LocalDateTime.now())
            .build();

        ChatMessage savedMessage = chatMessageRepository.save(message);
        return savedMessage;
    }
}
