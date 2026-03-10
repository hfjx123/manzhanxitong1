package com.managementor.Anime.mapper;

import java.util.List;
import com.managementor.Anime.domain.AExpenses;

/**
 * 支出管理Mapper接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface AExpensesMapper 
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
     * 删除支出管理
     * 
     * @param expenseId 支出管理主键
     * @return 结果
     */
    public int deleteAExpensesByExpenseId(Long expenseId);

    /**
     * 批量删除支出管理
     * 
     * @param expenseIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAExpensesByExpenseIds(Long[] expenseIds);
}
