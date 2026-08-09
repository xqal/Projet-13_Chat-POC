package com.yourcaryourway.controller;


import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;

import com.yourcaryourway.service.ChatService;
import com.yourcaryourway.dto.CreateSessionRequest;
import com.yourcaryourway.dto.ChatSessionResponse;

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

    //Recuperer les sessions
    @GetMapping("/api/chat/sessions")
    public List<ChatSessionResponse> getAllSessions() {
        return chatService.getAllSessions();
    }


}
