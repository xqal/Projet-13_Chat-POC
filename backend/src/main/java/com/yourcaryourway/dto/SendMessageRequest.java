package com.yourcaryourway.dto;

public record SendMessageRequest(
    String sender,
    String content
) {
}
