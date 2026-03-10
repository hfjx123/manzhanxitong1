package com.managementor.Anime.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.DataStatisticsMapper;
import com.managementor.Anime.service.IDataStatisticsService;

/**
 * 数据统计Service实现
 *
 * @author managementor
 * @date 2025-01-05
 */
@Service
public class DataStatisticsServiceImpl implements IDataStatisticsService
{
    @Autowired
    private DataStatisticsMapper dataStatisticsMapper;

    /**
     * 获取数据概览统计
     */
    @Override
    public Map<String, Object> getOverviewStatistics()
    {
        Map<String, Object> result = new HashMap<>();

        // 参展商总数
        result.put("totalExhibitors", dataStatisticsMapper.countExhibitors());

        // 门票总销量
        Long ticketQuantity = dataStatisticsMapper.sumTicketQuantity();
        result.put("totalTickets", ticketQuantity != null ? ticketQuantity : 0);

        // 总收入
        BigDecimal totalIncome = dataStatisticsMapper.sumTotalIncome();
        result.put("totalIncome", totalIncome != null ? totalIncome : BigDecimal.ZERO);

        // 总支出
        BigDecimal totalExpense = dataStatisticsMapper.sumTotalExpense();
        result.put("totalExpense", totalExpense != null ? totalExpense : BigDecimal.ZERO);

        // 净利润
        BigDecimal income = totalIncome != null ? totalIncome : BigDecimal.ZERO;
        BigDecimal expense = totalExpense != null ? totalExpense : BigDecimal.ZERO;
        result.put("netProfit", income.subtract(expense));

        // 比赛总数
        result.put("totalCompetitions", dataStatisticsMapper.countCompetitions());

        // 演出总数
        result.put("totalPerformances", dataStatisticsMapper.countPerformances());

        // 订单总数
        result.put("totalOrders", dataStatisticsMapper.countTicketOrders());

        return result;
    }

    /**
     * 获取门票销售趋势数据
     */
    @Override
    public Map<String, Object> getTicketSalesTrend(int days)
    {
        Map<String, Object> result = new HashMap<>();

        List<Map<String, Object>> trendData = dataStatisticsMapper.selectTicketSalesTrend(days);

        List<String> dates = new ArrayList<>();
        List<Long> sales = new ArrayList<>();
        List<BigDecimal> amounts = new ArrayList<>();

        for (Map<String, Object> item : trendData) {
            dates.add((String) item.get("date"));
            Object salesObj = item.get("sales");
            sales.add(salesObj != null ? ((Number) salesObj).longValue() : 0L);
            Object amountObj = item.get("amount");
            amounts.add(amountObj != null ? new BigDecimal(amountObj.toString()) : BigDecimal.ZERO);
        }

        result.put("dates", dates);
        result.put("sales", sales);
        result.put("amounts", amounts);

        return result;
    }

    /**
     * 获取收入分布
     */
    @Override
    public Map<String, Object> getIncomeDistribution()
    {
        Map<String, Object> result = new HashMap<>();

        List<Map<String, Object>> incomeData = dataStatisticsMapper.selectIncomeBySource();

        List<String> categories = new ArrayList<>();
        List<BigDecimal> values = new ArrayList<>();

        for (Map<String, Object> item : incomeData) {
            String category = (String) item.get("category");
            categories.add(category != null ? category : "其他");
            Object valueObj = item.get("value");
            values.add(valueObj != null ? new BigDecimal(valueObj.toString()) : BigDecimal.ZERO);
        }

        result.put("categories", categories);
        result.put("values", values);

        return result;
    }

    /**
     * 获取收入支出对比
     */
    @Override
    public Map<String, Object> getIncomeExpenseComparison()
    {
        Map<String, Object> result = new HashMap<>();

        // 获取收入分布
        List<Map<String, Object>> incomeData = dataStatisticsMapper.selectIncomeBySource();
        // 获取支出分布
        List<Map<String, Object>> expenseData = dataStatisticsMapper.selectExpenseByCategory();

        // 合并所有类别
        Set<String> allCategories = new LinkedHashSet<>();
        Map<String, BigDecimal> incomeMap = new HashMap<>();
        Map<String, BigDecimal> expenseMap = new HashMap<>();

        for (Map<String, Object> item : incomeData) {
            String category = (String) item.get("category");
            if (category != null) {
                allCategories.add(category);
                Object valueObj = item.get("value");
                incomeMap.put(category, valueObj != null ? new BigDecimal(valueObj.toString()) : BigDecimal.ZERO);
            }
        }

        for (Map<String, Object> item : expenseData) {
            String category = (String) item.get("category");
            if (category != null) {
                allCategories.add(category);
                Object valueObj = item.get("value");
                expenseMap.put(category, valueObj != null ? new BigDecimal(valueObj.toString()) : BigDecimal.ZERO);
            }
        }

        List<String> categories = new ArrayList<>(allCategories);
        List<BigDecimal> incomeValues = new ArrayList<>();
        List<BigDecimal> expenseValues = new ArrayList<>();

        for (String category : categories) {
            incomeValues.add(incomeMap.getOrDefault(category, BigDecimal.ZERO));
            expenseValues.add(expenseMap.getOrDefault(category, BigDecimal.ZERO));
        }

        result.put("categories", categories);
        result.put("income", incomeValues);
        result.put("expense", expenseValues);

        return result;
    }

    /**
     * 获取实时统计数据
     */
    @Override
    public Map<String, Object> getRealtimeStatistics()
    {
        Map<String, Object> result = new HashMap<>();

        // 今日门票销量
        Long todayTickets = dataStatisticsMapper.sumTodayTicketQuantity();
        result.put("todayTickets", todayTickets != null ? todayTickets : 0);

        // 今日收入
        BigDecimal todayIncome = dataStatisticsMapper.sumTodayIncome();
        result.put("todayIncome", todayIncome != null ? todayIncome : BigDecimal.ZERO);

        // 总门票销量
        Long totalTickets = dataStatisticsMapper.sumTicketQuantity();
        result.put("totalVisitors", totalTickets != null ? totalTickets : 0);

        // 总订单数
        result.put("totalOrders", dataStatisticsMapper.countTicketOrders());

        return result;
    }

    /**
     * 获取比赛统计
     */
    @Override
    public Map<String, Object> getCompetitionStatistics()
    {
        Map<String, Object> result = new HashMap<>();

        int totalCompetitions = dataStatisticsMapper.countCompetitions();
        int totalApplications = dataStatisticsMapper.countCompetitionApplications();
        int approvedApplications = dataStatisticsMapper.countApprovedCompetitionApplications();
        int pendingApplications = totalApplications - approvedApplications;

        result.put("totalCompetitions", totalCompetitions);
        result.put("totalApplications", totalApplications);
        result.put("approvedApplications", approvedApplications);
        result.put("pendingApplications", pendingApplications > 0 ? pendingApplications : 0);

        return result;
    }

    /**
     * 获取展位统计
     */
    @Override
    public Map<String, Object> getBoothStatistics()
    {
        Map<String, Object> result = new HashMap<>();

        int totalBooths = dataStatisticsMapper.countBooths();
        int occupiedBooths = dataStatisticsMapper.countOccupiedBooths();
        int availableBooths = totalBooths - occupiedBooths;

        // 计算占用率
        double occupancyRate = 0.0;
        if (totalBooths > 0) {
            occupancyRate = (double) occupiedBooths / totalBooths * 100;
            occupancyRate = Math.round(occupancyRate * 10) / 10.0; // 保留一位小数
        }

        result.put("totalBooths", totalBooths);
        result.put("occupiedBooths", occupiedBooths);
        result.put("availableBooths", availableBooths > 0 ? availableBooths : 0);
        result.put("occupancyRate", occupancyRate);

        return result;
    }

    /**
     * 获取综合仪表盘数据
     */
    @Override
    public Map<String, Object> getDashboardData()
    {
        Map<String, Object> result = new HashMap<>();

        // 概览数据
        result.put("overview", getOverviewStatistics());

        // 门票销售趋势（最近7天）
        result.put("ticketTrend", getTicketSalesTrend(7));

        // 收入分布
        result.put("incomeDistribution", getIncomeDistribution());

        // 收入支出对比
        result.put("incomeExpense", getIncomeExpenseComparison());

        // 实时数据
        result.put("realtime", getRealtimeStatistics());

        // 展位统计
        result.put("boothStats", getBoothStatistics());

        // 月度趋势（最近6个月）
        result.put("monthlyTrend", getMonthlyTrend(6));

        return result;
    }

    /**
     * 获取月度收入支出趋势
     */
    @Override
    public Map<String, Object> getMonthlyTrend(int months)
    {
        Map<String, Object> result = new HashMap<>();

        List<Map<String, Object>> trendData = dataStatisticsMapper.selectMonthlyIncomeExpenseTrend(months);

        List<String> monthList = new ArrayList<>();
        List<BigDecimal> incomeList = new ArrayList<>();
        List<BigDecimal> expenseList = new ArrayList<>();

        for (Map<String, Object> item : trendData) {
            monthList.add((String) item.get("month"));
            Object incomeObj = item.get("income");
            incomeList.add(incomeObj != null ? new BigDecimal(incomeObj.toString()) : BigDecimal.ZERO);
            Object expenseObj = item.get("expense");
            expenseList.add(expenseObj != null ? new BigDecimal(expenseObj.toString()) : BigDecimal.ZERO);
        }

        result.put("months", monthList);
        result.put("income", incomeList);
        result.put("expense", expenseList);

        return result;
    }
}
