package com.yourcaryourway.dto;

public record ChatSessionResponse(
    Long id,
    String userId,
    String status,
    String createdAt
) {
}
