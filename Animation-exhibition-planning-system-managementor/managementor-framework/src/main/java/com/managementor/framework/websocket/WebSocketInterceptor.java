package com.managementor.framework.websocket;

import java.util.Map;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

/**
 * WebSocket拦截器
 * 用于在WebSocket握手前进行身份验证等操作
 * 
 * @author managementor
 * @date 2025-01-XX
 */
public class WebSocketInterceptor implements HandshakeInterceptor
{
    /**
     * 握手前触发
     * 可以在这里进行身份验证、参数提取等操作
     */
    @Override
    public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response,
            WebSocketHandler wsHandler, Map<String, Object> attributes) throws Exception
    {
        // 从请求参数中获取用户ID或token
        String query = request.getURI().getQuery();
        if (query != null)
        {
            String[] params = query.split("&");
            for (String param : params)
            {
                String[] keyValue = param.split("=");
                if (keyValue.length == 2)
                {
                    if ("userId".equals(keyValue[0]))
                    {
                        attributes.put("userId", keyValue[1]);
                    }
                    else if ("token".equals(keyValue[0]))
                    {
                        attributes.put("token", keyValue[1]);
                        // 这里可以验证token，提取用户信息
                        // String userId = tokenService.getUserIdFromToken(keyValue[1]);
                        // attributes.put("userId", userId);
                    }
                }
            }
        }
        
        // 返回true允许连接，返回false拒绝连接
        return true;
    }

    /**
     * 握手后触发
     */
    @Override
    public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response,
            WebSocketHandler wsHandler, Exception exception)
    {
        // 握手后的处理逻辑
    }
}


