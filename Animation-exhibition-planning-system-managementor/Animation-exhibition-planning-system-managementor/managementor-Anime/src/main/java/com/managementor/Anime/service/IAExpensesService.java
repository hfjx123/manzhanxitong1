package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.AExpenses;

/**
 * 支出管理Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IAExpensesService 
{
    /**
     * 查询支出管理
     * 
     * @param expenseId 支出管理主键
     * @return 支出管理
     */
    public AExpenses selectAExpensesByExpenseId(Long expenseId);

    /**
     * 查询支出管理列表
     * 
     * @param aExpenses 支出管理
     * @return 支出管理集合
     */
    public List<AExpenses> selectAExpensesList(AExpenses aExpenses);

    /**
     * 新增支出管理
     * 
     * @param aExpenses 支出管理
     * @return 结果
     */
    public int insertAExpenses(AExpenses aExpenses);

    /**
     * 修改支出管理
     * 
     * @param aExpenses 支出管理
     * @return 结果
     */
    public int updateAExpenses(AExpenses aExpenses);

    /**
     * 批量删除支出管理
     * 
     * @param expenseIds 需要删除的支出管理主键集合
     * @return 结果
     */
    public int deleteAExpensesByExpenseIds(Long[] expenseIds);

    /**
     * 删除支出管理信息
     * 
     * @param expenseId 支出管理主键
     * @return 结果
     */
    public int deleteAExpensesByExpenseId(Long expenseId);
}
