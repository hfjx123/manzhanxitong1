package com.authguard.usersystem.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;

public class JwtUtils {
    private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256); // 生成安全密钥
    private static final long EXPIRATION_TIME = 30 * 60 * 1000; // 30分钟

    // 生成 Token
    public static String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username) // 设置主题（存储用户名）
                .setIssuedAt(new Date()) // 生成时间
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // 过期时间
                .signWith(SECRET_KEY) // 设置签名算法和密钥
                .compact();
    }

    // 验证 Token 并返回 Claims（包含所有信息）
    public static Claims validateToken(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY) // 设置签名密钥
                    .build()
                    .parseClaimsJws(token)
                    .getBody(); // 获取 Claims
        } catch (ExpiredJwtException e) {
            throw new RuntimeException("Token 已过期");
        } catch (JwtException e) {
            throw new RuntimeException("Token 无效");
        }
    }

    // **新增方法：解析 Token 并获取用户名**
    public static String parseToken(String token) {
        try {
            return validateToken(token).getSubject(); // 获取 Token 存储的用户名
        } catch (Exception e) {
            throw new RuntimeException("解析 Token 失败：" + e.getMessage());
        }
    }
}
