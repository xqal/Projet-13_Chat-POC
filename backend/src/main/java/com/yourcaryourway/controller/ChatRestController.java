package com.yourcaryourway.controller;


import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.yourcaryourway.service.ChatService;
import com.yourcaryourway.dto.CreateSessionRequest;
import com.yourcaryourway.dto.ChatSessionResponse;
import com.yourcaryourway.dto.SendMessageRequest;
import com.yourcaryourway.model.ChatMessage;

import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequiredArgsConstructor

public class ChatRestController {

    private final ChatService chatService;

    // Crée une session de chat
    @PostMapping("/api/chat/sessions")
    public ChatSessionResponse createSession(@RequestBody CreateSessionRequest request) {
        return chatService.createSession(request);
    }

    // Recuperer les sessions
    @GetMapping("/api/chat/sessions")
    public List<ChatSessionResponse> getAllSessions() {
        return chatService.getAllSessions();
    }

    // Recuperer sessions du client
    @GetMapping("/api/chat/sessions/{userId}")
    public List<ChatSessionResponse> getSessionsByUserId(@PathVariable String userId) {
        return chatService.getSessionsByUserId(userId);
    }

    // Recuperer messages d'une session
    @GetMapping("/api/chat/sessions/{sessionId}/messages")
    public List<ChatMessage> getMessagesBySessionId(@PathVariable Long sessionId) {
        return chatService.getMessagesBySessionId(sessionId);
    }

    /*Sauvegarder message dans une session
    
    @PostMapping("/api/chat/sessions/{sessionId}/messages")
    public ChatMessage sendMessage(@PathVariable Long sessionId, @RequestBody SendMessageRequest request) {
        return chatService.saveMessage(sessionId, request);
    }
    */


}
