package com.yourcaryourway.controller;


import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.yourcaryourway.service.ChatService;
import com.yourcaryourway.dto.CreateSessionRequest;
import com.yourcaryourway.dto.ChatSessionResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ChatRestController {

    private final ChatService chatService;

    // Crée une session de chat
    @PostMapping("/api/chat/sessions")
    public ChatSessionResponse createSession(@RequestBody CreateSessionRequest request) {
        return chatService.createSession(request);
    }


}
