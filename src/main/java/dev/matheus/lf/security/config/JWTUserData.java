package dev.matheus.lf.security.config;

import lombok.Builder;

@Builder
public record JWTUserData(Long userId, String email) {
}
