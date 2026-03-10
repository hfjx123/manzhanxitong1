package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.AExpensesMapper;
import com.managementor.Anime.domain.AExpenses;
import com.managementor.Anime.service.IAExpensesService;

/**
 * 支出管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class AExpensesServiceImpl implements IAExpensesService 
{
    @Autowired
    private AExpensesMapper aExpensesMapper;

    /**
     * 查询支出管理
     * 
     * @param expenseId 支出管理主键
     * @return 支出管理
     */
    @Override
    public AExpenses selectAExpensesByExpenseId(Long expenseId)
    {
        return aExpensesMapper.selectAExpensesByExpenseId(expenseId);
    }

    /**
     * 查询支出管理列表
     * 
     * @param aExpenses 支出管理
     * @return 支出管理
     */
    @Override
    public List<AExpenses> selectAExpensesList(AExpenses aExpenses)
    {
        return aExpensesMapper.selectAExpensesList(aExpenses);
    }

    /**
     * 新增支出管理
     * 
     * @param aExpenses 支出管理
     * @return 结果
     */
    @Override
    public int insertAExpenses(AExpenses aExpenses)
    {
        aExpenses.setCreateTime(DateUtils.getNowDate());
        return aExpensesMapper.insertAExpenses(aExpenses);
    }

    /**
     * 修改支出管理
     * 
     * @param aExpenses 支出管理
     * @return 结果
     */
    @Override
    public int updateAExpenses(AExpenses aExpenses)
    {
        aExpenses.setUpdateTime(DateUtils.getNowDate());
        return aExpensesMapper.updateAExpenses(aExpenses);
    }

    /**
     * 批量删除支出管理
     * 
     * @param expenseIds 需要删除的支出管理主键
     * @return 结果
     */
    @Override
    public int deleteAExpensesByExpenseIds(Long[] expenseIds)
    {
        return aExpensesMapper.deleteAExpensesByExpenseIds(expenseIds);
    }

    /**
     * 删除支出管理信息
     * 
     * @param expenseId 支出管理主键
     * @return 结果
     */
    @Override
    public int deleteAExpensesByExpenseId(Long expenseId)
    {
        return aExpensesMapper.deleteAExpensesByExpenseId(expenseId);
    }
}
