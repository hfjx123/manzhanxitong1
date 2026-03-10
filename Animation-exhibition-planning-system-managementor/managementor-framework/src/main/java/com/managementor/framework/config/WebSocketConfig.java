package com.managementor.framework.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
import com.managementor.framework.websocket.WebSocketHandler;
import com.managementor.framework.websocket.WebSocketInterceptor;

/**
 * WebSocket配置类
 * 用于实时数据推送、消息通知等功能
 * 
 * @author managementor
 * @date 2025-01-XX
 */
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer
{
    /**
     * WebSocket处理器注册
     */
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry)
    {
        // 注册WebSocket处理器，允许跨域
        registry.addHandler(webSocketHandler(), "/websocket")
                .addInterceptors(new WebSocketInterceptor())
                .setAllowedOrigins("*"); // 生产环境应配置具体域名
    }

    /**
     * WebSocketHandler Bean
     */
    @Bean
    public WebSocketHandler webSocketHandler()
    {
        return new WebSocketHandler();
    }
}

