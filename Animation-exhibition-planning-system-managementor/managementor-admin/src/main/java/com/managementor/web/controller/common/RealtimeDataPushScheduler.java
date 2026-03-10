package com.managementor.web.controller.common;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.managementor.Anime.service.IDataStatisticsService;
import com.managementor.framework.websocket.WebSocketService;

/**
 * 实时数据推送定时任务
 * 通过WebSocket定时推送统计数据到前端
 *
 * @author managementor
 * @date 2025-01-05
 */
@Component
public class RealtimeDataPushScheduler
{
    private static final Logger log = LoggerFactory.getLogger(RealtimeDataPushScheduler.class);

    @Autowired
    private WebSocketService webSocketService;

    @Autowired
    private IDataStatisticsService dataStatisticsService;

    /**
     * 推送实时统计数据
     * 每10秒执行一次
     */
    @Scheduled(fixedRate = 10000)
    public void pushRealtimeStatistics()
    {
        try
        {
            // 只有当有用户在线时才推送
            if (webSocketService.getConnectionCount() > 0)
            {
                Map<String, Object> realtimeData = dataStatisticsService.getRealtimeStatistics();
                // 添加在线用户数
                realtimeData.put("onlineUsers", webSocketService.getOnlineUserCount());
                webSocketService.broadcastRealtimeStatistics(realtimeData);
                log.debug("推送实时统计数据成功，在线连接数: {}", webSocketService.getConnectionCount());
            }
        }
        catch (Exception e)
        {
            log.error("推送实时统计数据失败", e);
        }
    }

    /**
     * 推送概览数据更新
     * 每分钟执行一次
     */
    @Scheduled(fixedRate = 60000)
    public void pushOverviewData()
    {
        try
        {
            if (webSocketService.getConnectionCount() > 0)
            {
                Map<String, Object> overviewData = dataStatisticsService.getOverviewStatistics();
                webSocketService.broadcastOverviewUpdate(overviewData);
                log.debug("推送概览数据成功");
            }
        }
        catch (Exception e)
        {
            log.error("推送概览数据失败", e);
        }
    }

    /**
     * 推送完整仪表盘数据
     * 每5分钟执行一次
     */
    @Scheduled(fixedRate = 300000)
    public void pushDashboardData()
    {
        try
        {
            if (webSocketService.getConnectionCount() > 0)
            {
                Map<String, Object> dashboardData = dataStatisticsService.getDashboardData();
                webSocketService.broadcastDashboardUpdate(dashboardData);
                log.debug("推送仪表盘数据成功");
            }
        }
        catch (Exception e)
        {
            log.error("推送仪表盘数据失败", e);
        }
    }
}
