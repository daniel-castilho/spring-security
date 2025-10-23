package dev.matheus.lf.security.config;

import dev.matheus.lf.security.entity.Role;
import lombok.Builder;

import java.util.List;

@Builder
public record JWTUserData(Long userId, String email, List<String> roles) {
}
