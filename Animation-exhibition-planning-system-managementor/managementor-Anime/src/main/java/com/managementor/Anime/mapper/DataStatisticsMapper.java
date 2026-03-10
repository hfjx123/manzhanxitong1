package com.managementor.Anime.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;

/**
 * 数据统计Mapper接口
 *
 * @author managementor
 * @date 2025-01-05
 */
public interface DataStatisticsMapper
{
    /**
     * 统计参展商总数
     */
    public int countExhibitors();

    /**
     * 统计门票订单总数
     */
    public int countTicketOrders();

    /**
     * 统计门票总销量
     */
    public Long sumTicketQuantity();

    /**
     * 统计总收入
     */
    public BigDecimal sumTotalIncome();

    /**
     * 统计总支出
     */
    public BigDecimal sumTotalExpense();

    /**
     * 统计比赛总数
     */
    public int countCompetitions();

    /**
     * 统计演出总数
     */
    public int countPerformances();

    /**
     * 统计展位总数
     */
    public int countBooths();

    /**
     * 统计已占用展位数
     */
    public int countOccupiedBooths();

    /**
     * 统计比赛报名总数
     */
    public int countCompetitionApplications();

    /**
     * 统计已审批通过的比赛报名数
     */
    public int countApprovedCompetitionApplications();

    /**
     * 按日期统计门票销售量（最近N天）
     */
    public List<Map<String, Object>> selectTicketSalesTrend(@Param("days") int days);

    /**
     * 按收入来源统计收入分布
     */
    public List<Map<String, Object>> selectIncomeBySource();

    /**
     * 按类别统计支出分布
     */
    public List<Map<String, Object>> selectExpenseByCategory();

    /**
     * 统计今日门票销量
     */
    public Long sumTodayTicketQuantity();

    /**
     * 统计今日收入
     */
    public BigDecimal sumTodayIncome();

    /**
     * 按月统计收入支出趋势（最近N个月）
     */
    public List<Map<String, Object>> selectMonthlyIncomeExpenseTrend(@Param("months") int months);
}
