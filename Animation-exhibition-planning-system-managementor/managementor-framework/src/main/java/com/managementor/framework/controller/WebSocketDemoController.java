package com.managementor.framework.controller;

import com.managementor.common.core.domain.AjaxResult;
import com.managementor.framework.websocket.WebSocketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * WebSocket演示控制器
 *
 * @author managementor
 */
@RestController
@RequestMapping("/demo/websocket")
public class WebSocketDemoController {

    @Autowired
    private WebSocketService webSocketService;

    /**
     * 发送消息给指定用户
     */
    @PostMapping("/sendToUser")
    public AjaxResult sendToUser(@RequestParam String userId, @RequestParam String message) {
        webSocketService.sendToUser(userId, message);
        return AjaxResult.success("消息已发送给用户: " + userId);
    }

    /**
     * 广播消息给所有在线用户
     */
    @PostMapping("/broadcast")
    public AjaxResult broadcast(@RequestParam String message) {
        webSocketService.broadcast(message);
        return AjaxResult.success("消息已广播给所有在线用户");
    }

    /**
     * 发送系统通知
     */
    @PostMapping("/sendNotification")
    public AjaxResult sendNotification(
            @RequestParam String userId,
            @RequestParam String title,
            @RequestParam String content) {
        webSocketService.sendNotification(userId, title, content);
        return AjaxResult.success("通知已发送");
    }

    /**
     * 发送展会实时数据
     */
    @PostMapping("/sendExhibitionData")
    public AjaxResult sendExhibitionData(@RequestParam String userId, @RequestParam String data) {
        webSocketService.sendExhibitionData(userId, data);
        return AjaxResult.success("展会数据已推送");
    }

    /**
     * 获取在线用户数
     */
    @GetMapping("/onlineCount")
    public AjaxResult getOnlineCount() {
        int count = webSocketService.getOnlineUserCount();
        return AjaxResult.success("当前在线用户数", count);
    }

    /**
     * 模拟实时数据推送
     */
    @PostMapping("/simulateRealTimeData")
    public AjaxResult simulateRealTimeData(@RequestParam String userId) {
        // 模拟展会实时数据
        String data = String.format(
            "{\"visitors\": %d, \"sales\": %.2f, \"timestamp\": %d}",
            (int)(Math.random() * 1000),
            Math.random() * 10000,
            System.currentTimeMillis()
        );

        webSocketService.sendExhibitionData(userId, data);
        return AjaxResult.success("实时数据已推送", data);
    }
}
