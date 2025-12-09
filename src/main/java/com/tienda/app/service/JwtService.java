package com.tienda.app.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    private static final long EXPIRATION = 1000 * 60 * 60 * 24; // 24h

    // =====================================================
    // KEY
    // =====================================================
    private Key getSignKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    // =====================================================
    // TOKEN CREATION
    // =====================================================
    public String generateToken(String username) {
        return generateToken(username, List.of("USER"));
    }

 public String generateToken(String username, Collection<String> roles) {

    return Jwts.builder()
            .setClaims(Map.of("roles", roles))
            .setSubject(username)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
            .signWith(getSignKey(), SignatureAlgorithm.HS256)
            .compact();
}


    // =====================================================
    // CLAIMS
    // =====================================================
    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    // =====================================================
    // ✅ VALIDACIÓN TOKEN
    // =====================================================
    public boolean isTokenValid(String token) {
        try {
            extractAllClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    // =====================================================
    // AUTHORITIES
    // =====================================================
    @SuppressWarnings("unchecked")
    public List<GrantedAuthority> extractAuthorities(String token) {

        Claims claims = extractAllClaims(token);

        List<String> roles = claims.get("roles", List.class);

        if (roles == null || roles.isEmpty()) {
            return List.of();
        }

        return roles.stream()
                .map(r -> new SimpleGrantedAuthority("ROLE_" + r))
                .collect(Collectors.toList());
    }
}
