package com.managementor.framework.websocket;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

/**
 * WebSocket处理器
 * 处理WebSocket连接、消息收发、连接管理
 * 
 * @author managementor
 * @date 2025-01-XX
 */
public class WebSocketHandler extends TextWebSocketHandler
{
    private static final Logger log = LoggerFactory.getLogger(WebSocketHandler.class);

    /** 存储所有WebSocket会话 */
    private static final ConcurrentHashMap<String, WebSocketSession> sessions = new ConcurrentHashMap<>();

    /** 存储用户ID和会话的映射关系 */
    private static final ConcurrentHashMap<String, CopyOnWriteArraySet<WebSocketSession>> userSessions = new ConcurrentHashMap<>();

    /**
     * 建立连接后触发
     */
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception
    {
        String sessionId = session.getId();
        String userId = getUserIdFromSession(session);
        
        sessions.put(sessionId, session);
        
        if (userId != null)
        {
            userSessions.computeIfAbsent(userId, k -> new CopyOnWriteArraySet<>()).add(session);
            log.info("WebSocket连接建立成功, sessionId: {}, userId: {}, 当前在线用户数: {}", 
                    sessionId, userId, userSessions.size());
        }
        else
        {
            log.info("WebSocket连接建立成功, sessionId: {}, 当前连接数: {}", sessionId, sessions.size());
        }
        
        // 发送连接成功消息
        sendMessage(session, "连接成功");
    }

    /**
     * 接收消息时触发
     */
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception
    {
        String payload = message.getPayload();
        String userId = getUserIdFromSession(session);
        
        log.debug("收到WebSocket消息, sessionId: {}, userId: {}, message: {}", 
                session.getId(), userId, payload);
        
        // 这里可以处理客户端发送的消息，比如心跳包、订阅等
        // 简单实现：回显消息
        sendMessage(session, "收到消息: " + payload);
    }

    /**
     * 连接关闭时触发
     */
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception
    {
        String sessionId = session.getId();
        String userId = getUserIdFromSession(session);
        
        sessions.remove(sessionId);
        
        if (userId != null)
        {
            CopyOnWriteArraySet<WebSocketSession> userSessionSet = userSessions.get(userId);
            if (userSessionSet != null)
            {
                userSessionSet.remove(session);
                if (userSessionSet.isEmpty())
                {
                    userSessions.remove(userId);
                }
            }
            log.info("WebSocket连接关闭, sessionId: {}, userId: {}, 当前在线用户数: {}", 
                    sessionId, userId, userSessions.size());
        }
        else
        {
            log.info("WebSocket连接关闭, sessionId: {}, 当前连接数: {}", sessionId, sessions.size());
        }
    }

    /**
     * 发生错误时触发
     */
    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception
    {
        log.error("WebSocket传输错误, sessionId: {}", session.getId(), exception);
        afterConnectionClosed(session, CloseStatus.SERVER_ERROR);
    }

    /**
     * 发送消息给指定会话
     * 
     * @param session WebSocket会话
     * @param message 消息内容
     */
    public void sendMessage(WebSocketSession session, String message)
    {
        try
        {
            if (session.isOpen())
            {
                session.sendMessage(new TextMessage(message));
            }
        }
        catch (IOException e)
        {
            log.error("发送WebSocket消息失败, sessionId: {}", session.getId(), e);
        }
    }

    /**
     * 发送消息给指定用户的所有会话
     * 
     * @param userId 用户ID
     * @param message 消息内容
     */
    public void sendMessageToUser(String userId, String message)
    {
        CopyOnWriteArraySet<WebSocketSession> userSessionSet = userSessions.get(userId);
        if (userSessionSet != null)
        {
            userSessionSet.forEach(session -> {
                if (session.isOpen())
                {
                    sendMessage(session, message);
                }
            });
        }
    }

    /**
     * 广播消息给所有连接
     * 
     * @param message 消息内容
     */
    public void broadcast(String message)
    {
        sessions.values().forEach(session -> {
            if (session.isOpen())
            {
                sendMessage(session, message);
            }
        });
    }

    /**
     * 从会话中获取用户ID
     * 
     * @param session WebSocket会话
     * @return 用户ID
     */
    private String getUserIdFromSession(WebSocketSession session)
    {
        // 从session的attributes中获取用户信息
        // 实际使用时可以从JWT token中解析用户ID
        Object userId = session.getAttributes().get("userId");
        return userId != null ? userId.toString() : null;
    }

    /**
     * 获取当前在线用户数
     * 
     * @return 在线用户数
     */
    public int getOnlineUserCount()
    {
        return userSessions.size();
    }

    /**
     * 获取当前连接数
     * 
     * @return 连接数
     */
    public int getConnectionCount()
    {
        return sessions.size();
    }
}

