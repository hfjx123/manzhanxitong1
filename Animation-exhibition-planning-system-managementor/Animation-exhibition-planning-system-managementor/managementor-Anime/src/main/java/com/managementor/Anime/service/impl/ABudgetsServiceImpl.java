package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ABudgetsMapper;
import com.managementor.Anime.domain.ABudgets;
import com.managementor.Anime.service.IABudgetsService;

/**
 * 预算管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ABudgetsServiceImpl implements IABudgetsService 
{
    @Autowired
    private ABudgetsMapper aBudgetsMapper;

    /**
     * 查询预算管理
     * 
     * @param budgetId 预算管理主键
     * @return 预算管理
     */
    @Override
    public ABudgets selectABudgetsByBudgetId(Long budgetId)
    {
        return aBudgetsMapper.selectABudgetsByBudgetId(budgetId);
    }

    /**
     * 查询预算管理列表
     * 
     * @param aBudgets 预算管理
     * @return 预算管理
     */
    @Override
    public List<ABudgets> selectABudgetsList(ABudgets aBudgets)
    {
        return aBudgetsMapper.selectABudgetsList(aBudgets);
    }

    /**
     * 新增预算管理
     * 
     * @param aBudgets 预算管理
     * @return 结果
     */
    @Override
    public int insertABudgets(ABudgets aBudgets)
    {
        aBudgets.setCreateTime(DateUtils.getNowDate());
        return aBudgetsMapper.insertABudgets(aBudgets);
    }

    /**
     * 修改预算管理
     * 
     * @param aBudgets 预算管理
     * @return 结果
     */
    @Override
    public int updateABudgets(ABudgets aBudgets)
    {
        aBudgets.setUpdateTime(DateUtils.getNowDate());
        return aBudgetsMapper.updateABudgets(aBudgets);
    }

    /**
     * 批量删除预算管理
     * 
     * @param budgetIds 需要删除的预算管理主键
     * @return 结果
     */
    @Override
    public int deleteABudgetsByBudgetIds(Long[] budgetIds)
    {
        return aBudgetsMapper.deleteABudgetsByBudgetIds(budgetIds);
    }

    /**
     * 删除预算管理信息
     * 
     * @param budgetId 预算管理主键
     * @return 结果
     */
    @Override
    public int deleteABudgetsByBudgetId(Long budgetId)
    {
        return aBudgetsMapper.deleteABudgetsByBudgetId(budgetId);
    }
}
