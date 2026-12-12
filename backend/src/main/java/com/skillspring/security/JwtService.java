
package com.skillspring.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtService {

    @Value("${app.jwt.secret}")
    String secret;

    @Value("${app.jwt.expiration-ms}")
    long expiration;

    SecretKey key() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String create(String email) {
        long n = System.currentTimeMillis();

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date(n))
                .expiration(new Date(n + expiration))
                .signWith(key())
                .compact();
    }

    public String read(String token) {
        return Jwts.parser()
                .verifyWith(key())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}

