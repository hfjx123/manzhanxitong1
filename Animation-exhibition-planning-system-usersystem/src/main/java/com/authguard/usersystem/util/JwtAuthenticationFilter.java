package com.authguard.usersystem.util;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    // 创建日志记录器
    private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String requestURI = request.getRequestURI();

        // 判断是否为登录或注册接口，放行这些请求
        if ("/api/users/login".equals(requestURI) || "/api/users/register".equals(requestURI)) {
            filterChain.doFilter(request, response);  // 放行这些请求
            return;  // 跳过 Token 校验，直接进入后续处理
        }

        String token = request.getHeader("Authorization"); // 从请求头中获取 Token

        if (token == null || token.isEmpty() || !token.startsWith("Bearer ")) {
            // 如果没有 Token，记录日志并返回 401 错误，不放行请求
            log.error("No valid token provided.");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token 缺失或格式错误");
            return;
        }

        try {
            // 验证 Token
            String jwtToken = token.substring(7); // 去掉 "Bearer " 前缀
            Claims claims = JwtUtils.validateToken(jwtToken); // 验证 Token
            request.setAttribute("accountName", claims.getSubject()); // 将 accountName 存储到请求中
            log.info("Claims: {}", claims);  // 记录日志
        } catch (RuntimeException e) {
            // Token 验证失败，记录错误日志并返回未授权
            log.error("Token validation failed: {}", e.getMessage());
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token 无效或已过期");
            return;
        }

        // 放行请求
        filterChain.doFilter(request, response);
    }
}