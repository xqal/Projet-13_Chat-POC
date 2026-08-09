package com.yourcaryourway.dto;

public record CreateSessionRequest (
    String userId,
    String supportId
) {
}
