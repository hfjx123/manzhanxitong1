package com.managementor.framework.websocket;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * WebSocket服务类
 * 提供WebSocket消息推送的便捷方法
 *
 * @author managementor
 * @date 2025-01-05
 */
@Service
public class WebSocketService
{
    @Autowired
    private WebSocketHandler webSocketHandler;

    /**
     * 发送消息给指定用户
     *
     * @param userId 用户ID
     * @param message 消息内容
     */
    public void sendToUser(String userId, String message)
    {
        webSocketHandler.sendMessageToUser(userId, message);
    }

    /**
     * 广播消息给所有在线用户
     *
     * @param message 消息内容
     */
    public void broadcast(String message)
    {
        webSocketHandler.broadcast(message);
    }

    /**
     * 发送展会实时数据更新通知
     *
     * @param userId 用户ID
     * @param data 数据内容（JSON格式）
     */
    public void sendExhibitionData(String userId, String data)
    {
        sendToUser(userId, "{\"type\":\"exhibition\",\"data\":" + data + "}");
    }

    /**
     * 发送系统通知
     *
     * @param userId 用户ID
     * @param title 通知标题
     * @param content 通知内容
     */
    public void sendNotification(String userId, String title, String content)
    {
        JSONObject message = new JSONObject();
        message.put("type", "notification");
        message.put("title", title);
        message.put("content", content);
        sendToUser(userId, message.toJSONString());
    }

    /**
     * 广播系统通知
     *
     * @param title 通知标题
     * @param content 通知内容
     */
    public void broadcastNotification(String title, String content)
    {
        JSONObject message = new JSONObject();
        message.put("type", "notification");
        message.put("title", title);
        message.put("content", content);
        broadcast(message.toJSONString());
    }

    /**
     * 广播实时统计数据
     *
     * @param realtimeData 实时数据Map
     */
    public void broadcastRealtimeStatistics(Map<String, Object> realtimeData)
    {
        JSONObject message = new JSONObject();
        message.put("type", "realtime_statistics");
        message.put("data", realtimeData);
        message.put("timestamp", System.currentTimeMillis());
        broadcast(message.toJSONString());
    }

    /**
     * 广播仪表盘数据更新
     *
     * @param dashboardData 仪表盘数据
     */
    public void broadcastDashboardUpdate(Map<String, Object> dashboardData)
    {
        JSONObject message = new JSONObject();
        message.put("type", "dashboard_update");
        message.put("data", dashboardData);
        message.put("timestamp", System.currentTimeMillis());
        broadcast(message.toJSONString());
    }

    /**
     * 广播概览数据更新
     *
     * @param overviewData 概览数据
     */
    public void broadcastOverviewUpdate(Map<String, Object> overviewData)
    {
        JSONObject message = new JSONObject();
        message.put("type", "overview_update");
        message.put("data", overviewData);
        message.put("timestamp", System.currentTimeMillis());
        broadcast(message.toJSONString());
    }

    /**
     * 发送任务进度更新
     *
     * @param userId 用户ID
     * @param taskId 任务ID
     * @param progress 进度(0-100)
     * @param message 消息
     */
    public void sendTaskProgress(String userId, String taskId, int progress, String message)
    {
        JSONObject data = new JSONObject();
        data.put("type", "task_progress");
        data.put("taskId", taskId);
        data.put("progress", progress);
        data.put("message", message);
        sendToUser(userId, data.toJSONString());
    }

    /**
     * 获取在线用户数
     *
     * @return 在线用户数
     */
    public int getOnlineUserCount()
    {
        return webSocketHandler.getOnlineUserCount();
    }

    /**
     * 获取连接数
     *
     * @return 连接数
     */
    public int getConnectionCount()
    {
        return webSocketHandler.getConnectionCount();
    }
}


