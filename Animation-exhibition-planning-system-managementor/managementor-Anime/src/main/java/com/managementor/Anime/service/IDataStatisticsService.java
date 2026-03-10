package com.managementor.Anime.service;

import java.util.Map;

/**
 * 数据统计Service接口
 *
 * @author managementor
 * @date 2025-01-05
 */
public interface IDataStatisticsService
{
    /**
     * 获取数据概览统计
     */
    public Map<String, Object> getOverviewStatistics();

    /**
     * 获取门票销售趋势数据
     */
    public Map<String, Object> getTicketSalesTrend(int days);

    /**
     * 获取参展商/收入分布
     */
    public Map<String, Object> getIncomeDistribution();

    /**
     * 获取收入支出对比
     */
    public Map<String, Object> getIncomeExpenseComparison();

    /**
     * 获取实时统计数据
     */
    public Map<String, Object> getRealtimeStatistics();

    /**
     * 获取比赛统计
     */
    public Map<String, Object> getCompetitionStatistics();

    /**
     * 获取展位统计
     */
    public Map<String, Object> getBoothStatistics();

    /**
     * 获取综合仪表盘数据
     */
    public Map<String, Object> getDashboardData();

    /**
     * 获取月度收入支出趋势
     */
    public Map<String, Object> getMonthlyTrend(int months);
}
