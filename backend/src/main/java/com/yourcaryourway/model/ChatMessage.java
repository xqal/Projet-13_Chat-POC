package com.yourcaryourway.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "chat_message")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false)
    private ChatSession session;
    
    @Column(nullable = false)
    private String content;
    
    @Column(nullable = false)
    private String sender;

    @Column(nullable = false)
    private LocalDateTime sendAt;
}
