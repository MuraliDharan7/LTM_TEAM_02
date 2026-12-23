package com.edutech.progressive.jwt;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.edutech.progressive.entity.User;
import com.edutech.progressive.repository.UserRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final UserRepository userRepository;

    private static final String SECRET_KEY =
            "secretKey000000000000000000000000000000";

    private static final long EXPIRATION_TIME =
            1000L * 60 * 60 * 10;

    public JwtUtil(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateToken(String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            throw new IllegalArgumentException(
                    "User not found: " + username
            );
        }

        Map<String, Object> claims = new HashMap<>();

        claims.put("role", user.getRole());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + EXPIRATION_TIME
                        )
                )
                .signWith(
                        getSigningKey(),
                        SignatureAlgorithm.HS256
                )
                .compact();
    }

    public Claims extractAllClaims(String token) {

        try {
            return Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }

    public String extractUsername(String token) {

        Claims claims = extractAllClaims(token);

        if (claims == null) {
            return null;
        }

        return claims.getSubject();
    }

    public boolean isTokenExpired(String token) {

        Claims claims = extractAllClaims(token);

        if (claims == null || claims.getExpiration() == null) {
            return true;
        }

        return !claims.getExpiration().after(new Date());
    }

    public boolean validateToken(
            String token,
            UserDetails userDetails) {

        if (userDetails == null) {
            return false;
        }

        try {
            String username = extractUsername(token);

            return username != null
                    && username.equals(userDetails.getUsername())
                    && !isTokenExpired(token);

        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}