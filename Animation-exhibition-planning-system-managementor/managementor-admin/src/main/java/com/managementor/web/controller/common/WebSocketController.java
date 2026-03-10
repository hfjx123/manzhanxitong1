package com.managementor.web.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.managementor.common.core.controller.BaseController;
import com.managementor.common.core.domain.AjaxResult;
import com.managementor.framework.websocket.WebSocketService;

import java.util.Map;

/**
 * WebSocket消息推送Controller
 * 提供WebSocket消息推送的HTTP接口
 * 
 * @author managementor
 * @date 2025-01-XX
 */
@RestController
@RequestMapping("/common/websocket")
public class WebSocketController extends BaseController
{
    @Autowired
    private WebSocketService webSocketService;

    /**
     * 发送消息给指定用户
     */
    @PreAuthorize("@ss.hasPermi('common:websocket:send')")
    @PostMapping("/sendToUser")
    public AjaxResult sendToUser(@RequestBody Map<String, String> params)
    {
        String userId = params.get("userId");
        String message = params.get("message");
        
        if (userId == null || message == null)
        {
            return AjaxResult.error("参数不能为空");
        }
        
        webSocketService.sendToUser(userId, message);
        return AjaxResult.success("消息发送成功");
    }

    /**
     * 广播消息给所有在线用户
     */
    @PreAuthorize("@ss.hasPermi('common:websocket:broadcast')")
    @PostMapping("/broadcast")
    public AjaxResult broadcast(@RequestBody Map<String, String> params)
    {
        String message = params.get("message");
        
        if (message == null)
        {
            return AjaxResult.error("消息内容不能为空");
        }
        
        webSocketService.broadcast(message);
        return AjaxResult.success("广播消息发送成功");
    }

    /**
     * 发送系统通知
     */
    @PreAuthorize("@ss.hasPermi('common:websocket:notification')")
    @PostMapping("/sendNotification")
    public AjaxResult sendNotification(@RequestBody Map<String, String> params)
    {
        String userId = params.get("userId");
        String title = params.get("title");
        String content = params.get("content");
        
        if (userId == null || title == null || content == null)
        {
            return AjaxResult.error("参数不能为空");
        }
        
        webSocketService.sendNotification(userId, title, content);
        return AjaxResult.success("通知发送成功");
    }

    /**
     * 获取在线用户数
     */
    @PreAuthorize("@ss.hasPermi('common:websocket:view')")
    @PostMapping("/getOnlineCount")
    public AjaxResult getOnlineCount()
    {
        int count = webSocketService.getOnlineUserCount();
        return AjaxResult.success(count);
    }
}


