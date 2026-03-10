package com.managementor.web.controller.Anime;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.managementor.common.core.controller.BaseController;
import com.managementor.common.core.domain.AjaxResult;
import com.managementor.framework.websocket.WebSocketService;
import com.managementor.Anime.service.IDataStatisticsService;

/**
 * 数据统计分析Controller
 * 提供展会数据统计、分析接口，用于数据可视化展示
 *
 * @author managementor
 * @date 2025-01-05
 */
@RestController
@RequestMapping("/anime/statistics")
public class DataStatisticsController extends BaseController
{
    @Autowired
    private WebSocketService webSocketService;

    @Autowired
    private IDataStatisticsService dataStatisticsService;

    /**
     * 获取展会数据概览统计
     * 包括：总参展商数、总门票数、总收入、总支出等
     */
    @GetMapping("/overview")
    public AjaxResult getOverviewStatistics()
    {
        Map<String, Object> result = dataStatisticsService.getOverviewStatistics();
        return AjaxResult.success(result);
    }

    /**
     * 获取门票销售趋势数据（按日期）
     * 用于折线图展示
     */
    @GetMapping("/ticketTrend")
    public AjaxResult getTicketSalesTrend(@RequestParam(defaultValue = "7") int days)
    {
        Map<String, Object> result = dataStatisticsService.getTicketSalesTrend(days);
        return AjaxResult.success(result);
    }

    /**
     * 获取收入分布
     * 用于饼图展示
     */
    @GetMapping("/exhibitorDistribution")
    public AjaxResult getIncomeDistribution()
    {
        Map<String, Object> result = dataStatisticsService.getIncomeDistribution();
        return AjaxResult.success(result);
    }

    /**
     * 获取收入支出对比
     * 用于柱状图展示
     */
    @GetMapping("/incomeExpense")
    public AjaxResult getIncomeExpense()
    {
        Map<String, Object> result = dataStatisticsService.getIncomeExpenseComparison();
        return AjaxResult.success(result);
    }

    /**
     * 获取实时数据统计
     * 结合WebSocket实现实时推送
     */
    @GetMapping("/realtime")
    public AjaxResult getRealtimeStatistics()
    {
        Map<String, Object> result = dataStatisticsService.getRealtimeStatistics();
        result.put("onlineUsers", webSocketService.getOnlineUserCount());
        return AjaxResult.success(result);
    }

    /**
     * 获取比赛报名统计
     */
    @GetMapping("/competitionStatistics")
    public AjaxResult getCompetitionStatistics()
    {
        Map<String, Object> result = dataStatisticsService.getCompetitionStatistics();
        return AjaxResult.success(result);
    }

    /**
     * 获取展位使用情况统计
     */
    @GetMapping("/boothStatistics")
    public AjaxResult getBoothStatistics()
    {
        Map<String, Object> result = dataStatisticsService.getBoothStatistics();
        return AjaxResult.success(result);
    }

    /**
     * 获取综合数据报表（用于数据大屏）
     */
    @GetMapping("/dashboard")
    public AjaxResult getDashboardData()
    {
        Map<String, Object> result = dataStatisticsService.getDashboardData();
        // 添加WebSocket在线用户数
        Map<String, Object> realtime = (Map<String, Object>) result.get("realtime");
        if (realtime != null) {
            realtime.put("onlineUsers", webSocketService.getOnlineUserCount());
        }
        return AjaxResult.success(result);
    }

    /**
     * 获取月度收入支出趋势
     */
    @GetMapping("/monthlyTrend")
    public AjaxResult getMonthlyTrend(@RequestParam(defaultValue = "6") int months)
    {
        Map<String, Object> result = dataStatisticsService.getMonthlyTrend(months);
        return AjaxResult.success(result);
    }

    /**
     * 触发WebSocket推送（供外部系统调用）
     * 当门票下单等事件发生时，调用此接口触发实时数据推送
     *
     * @param eventType 事件类型：ticket_order(门票下单), income_update(收入更新)等
     */
    @PostMapping("/pushUpdate")
    public AjaxResult pushUpdate(@RequestParam(defaultValue = "ticket_order") String eventType)
    {
        try {
            // 获取最新的实时统计数据
            Map<String, Object> realtimeData = dataStatisticsService.getRealtimeStatistics();
            realtimeData.put("eventType", eventType);
            realtimeData.put("timestamp", System.currentTimeMillis());

            // 通过WebSocket广播实时数据
            webSocketService.broadcastRealtimeStatistics(realtimeData);

            // 同时广播概览数据更新
            Map<String, Object> overviewData = dataStatisticsService.getOverviewStatistics();
            webSocketService.broadcastOverviewUpdate(overviewData);

            return AjaxResult.success("推送成功");
        } catch (Exception e) {
            return AjaxResult.error("推送失败: " + e.getMessage());
        }
    }
}


