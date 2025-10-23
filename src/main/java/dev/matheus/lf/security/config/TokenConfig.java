package dev.matheus.lf.security.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import dev.matheus.lf.security.entity.User;
import org.springframework.context.annotation.Configuration;

import java.time.Instant;
import java.util.Optional;

@Configuration
public class TokenConfig {

    private String secret = "jwtsecret25";

    public String generateToken(User user) {
        Algorithm algorithm = Algorithm.HMAC256(secret);
        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(86400);

        return JWT.create()
                .withClaim("userId", user.getId())
                .withClaim("roles", user.getRoles().stream().map(Enum::name).toList())
                .withSubject(user.getEmail())
                .withExpiresAt(expiresAt)
                .withIssuedAt(now)
                .sign(algorithm);
    }


    public Optional<JWTUserData> validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            long leeway = 60;

            DecodedJWT jwt = JWT.require(algorithm)
                    .acceptLeeway(leeway)
                    .build()
                    .verify(token);

            return Optional.of(JWTUserData.builder()
                    .userId(jwt.getClaim("userId").asLong())
                    .email(jwt.getSubject())
                    .roles(jwt.getClaim("roles").asList(String.class))
                    .build());

        } catch (JWTVerificationException ex) {
            return Optional.empty();
        }
    }
}
