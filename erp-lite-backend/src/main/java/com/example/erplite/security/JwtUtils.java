package com.example.erplite.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtils {

    @Value("${erp.jwt.secret}")
    private String secret;

    @Value("${erp.jwt.expiration}")
    private long expiration; // ms

    private Key key;

    @PostConstruct
    public void init() {
        // Ensure secret is long enough
        if (secret.length() < 32) {
            throw new IllegalArgumentException("JWT Secret must be at least 32 characters long");
        }
        this.key = Keys.hmacShaKeyFor(secret.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    public String generateToken(String username) {
        return generateToken(username, new HashMap<>());
    }

    public String generateToken(String username, Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key)
                .compact();
    }

    public String getUsernameFromToken(String token) {
        return getClaimsFromToken(token).getSubject();
    }

    public boolean validateToken(String token) {
        try {
            getClaimsFromToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if token is nearing expiration (Sliding Window logic)
     * 
     * @param token current token
     * @return true if token needs refresh (e.g. within last 1/3 of life)
     */
    public boolean canTokenBeRefreshed(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            Date exp = claims.getExpiration();
            Date iat = claims.getIssuedAt();
            long lifeTime = exp.getTime() - iat.getTime();
            long remaining = exp.getTime() - System.currentTimeMillis();

            // Refund if remaining time is less than 50% of total lifetime
            // e.g. 30min life, if < 15min left, refresh it.
            // This ensures user won't get kicked out if they are active.
            return remaining < (lifeTime / 2);
        } catch (Exception e) {
            return false;
        }
    }

    private Claims getClaimsFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
