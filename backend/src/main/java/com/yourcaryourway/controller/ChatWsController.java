package com.yourcaryourway.controller;



import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.RestController;

import com.yourcaryourway.dto.SendMessageRequest;
import com.yourcaryourway.model.ChatMessage;
import com.yourcaryourway.service.ChatService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ChatWsController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;
    
   @MessageMapping("/chat/{sessionId}")
   public void sendMessage(@DestinationVariable Long sessionId, SendMessageRequest request) {
       System.out.println("Message recu: " + request.content() + " utilisateur: " + request.sender());

       ChatMessage savedMessage = chatService.saveMessage(sessionId, request);
       messagingTemplate.convertAndSend("/topic/messages/" + sessionId, savedMessage);
   }

}
