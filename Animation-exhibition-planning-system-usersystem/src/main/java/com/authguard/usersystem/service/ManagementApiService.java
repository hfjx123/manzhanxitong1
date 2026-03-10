package com.authguard.usersystem.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * 管理端API调用服务
 * 用于在用户端事件发生时通知管理端
 */
@Service
public class ManagementApiService {

    private static final Logger log = LoggerFactory.getLogger(ManagementApiService.class);

    @Value("${management.api.base-url:http://localhost:8080}")
    private String managementApiBaseUrl;

    private final RestTemplate restTemplate;

    public ManagementApiService() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * 触发管理端WebSocket推送
     * @param eventType 事件类型
     */
    public void triggerPushUpdate(String eventType) {
        try {
            String url = managementApiBaseUrl + "/anime/statistics/pushUpdate?eventType=" + eventType;
            restTemplate.postForObject(url, null, String.class);
            log.info("成功触发管理端推送, eventType: {}", eventType);
        } catch (Exception e) {
            log.error("触发管理端推送失败: {}", e.getMessage());
            // 不抛出异常，避免影响主业务流程
        }
    }

    /**
     * 触发门票订单推送
     */
    public void triggerTicketOrderPush() {
        triggerPushUpdate("ticket_order");
    }
}
