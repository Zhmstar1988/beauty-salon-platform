package com.beauty.auth.service.impl;

import com.beauty.common.exception.BizException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT 认证服务 — 使用 JJWT 0.12.x API
 */
@Service
public class JwtAuthService {

    @Value("${beauty.jwt.secret:beauty-salon-jwt-secret-key-must-be-at-least-32-bytes-long-for-hmacsha256!}")
    private String secret;

    @Value("${beauty.jwt.expire-minutes:60}")
    private long expireMinutes;

    /** 生成 JWT token, sub=userId, claims 含 role */
    public String generateToken(String userId, String role, String username) {
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        claims.put("username", username);
        return Jwts.builder()
                .subject(userId)
                .claims(claims)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expireMinutes * 60 * 1000))
                .signWith(key)
                .compact();
    }

    /** 解析 JWT — JJWT 0.12.x API: parseSignedClaims */
    public Claims parseToken(String token) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
            return Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception e) {
            throw BizException.of(401, "Token 无效或已过期: " + e.getMessage());
        }
    }
}