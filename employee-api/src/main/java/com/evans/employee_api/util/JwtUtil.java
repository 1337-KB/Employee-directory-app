package com.evans.employee_api.util;

import java.util.Date;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

public class JwtUtil {
    public static String generateToken(String username){
        String secret = System.getenv("JWT_SECRET");
        if (secret == null){
            throw new IllegalStateException("Secret key not initialized");
        }
        return Jwts.builder()
            .setSubject(username)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 3600000)) // 1 hour expiration
            .signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret)), io.jsonwebtoken.SignatureAlgorithm.HS256)
            .compact();
    }

    public static String extractUsername(String token){
        String secret = System.getenv("JWT_SECRET");
        if (secret == null){
            throw new IllegalStateException("Secret key not initialized");
        }
        return Jwts.parserBuilder()
            .setSigningKey(Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret)))
            .build()
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
    }
}
