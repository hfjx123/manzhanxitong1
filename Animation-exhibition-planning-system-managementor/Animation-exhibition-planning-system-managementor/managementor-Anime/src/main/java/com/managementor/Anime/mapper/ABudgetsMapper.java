package com.managementor.Anime.mapper;

import java.util.List;
import com.managementor.Anime.domain.ABudgets;

/**
 * 预算管理Mapper接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface ABudgetsMapper 
{
    /**
     * 查询预算管理
     * 
     * @param budgetId 预算管理主键
     * @return 预算管理
     */
    public ABudgets selectABudgetsByBudgetId(Long budgetId);

    /**
     * 查询预算管理列表
     * 
     * @param aBudgets 预算管理
     * @return 预算管理集合
     */
    public List<ABudgets> selectABudgetsList(ABudgets aBudgets);

    /**
     * 新增预算管理
     * 
     * @param aBudgets 预算管理
     * @return 结果
     */
    public int insertABudgets(ABudgets aBudgets);

    /**
     * 修改预算管理
     * 
     * @param aBudgets 预算管理
     * @return 结果
     */
    public int updateABudgets(ABudgets aBudgets);

    /**
     * 删除预算管理
     * 
     * @param budgetId 预算管理主键
     * @return 结果
     */
    public int deleteABudgetsByBudgetId(Long budgetId);

    /**
     * 批量删除预算管理
     * 
     * @param budgetIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteABudgetsByBudgetIds(Long[] budgetIds);
}
