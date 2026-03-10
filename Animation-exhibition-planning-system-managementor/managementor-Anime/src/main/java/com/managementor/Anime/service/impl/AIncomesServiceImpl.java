package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.AIncomesMapper;
import com.managementor.Anime.domain.AIncomes;
import com.managementor.Anime.service.IAIncomesService;

/**
 * 收入管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class AIncomesServiceImpl implements IAIncomesService 
{
    @Autowired
    private AIncomesMapper aIncomesMapper;

    /**
     * 查询收入管理
     * 
     * @param incomeId 收入管理主键
     * @return 收入管理
     */
    @Override
    public AIncomes selectAIncomesByIncomeId(Long incomeId)
    {
        return aIncomesMapper.selectAIncomesByIncomeId(incomeId);
    }

    /**
     * 查询收入管理列表
     * 
     * @param aIncomes 收入管理
     * @return 收入管理
     */
    @Override
    public List<AIncomes> selectAIncomesList(AIncomes aIncomes)
    {
        return aIncomesMapper.selectAIncomesList(aIncomes);
    }

    /**
     * 新增收入管理
     * 
     * @param aIncomes 收入管理
     * @return 结果
     */
    @Override
    public int insertAIncomes(AIncomes aIncomes)
    {
        aIncomes.setCreateTime(DateUtils.getNowDate());
        return aIncomesMapper.insertAIncomes(aIncomes);
    }

    /**
     * 修改收入管理
     * 
     * @param aIncomes 收入管理
     * @return 结果
     */
    @Override
    public int updateAIncomes(AIncomes aIncomes)
    {
        aIncomes.setUpdateTime(DateUtils.getNowDate());
        return aIncomesMapper.updateAIncomes(aIncomes);
    }

    /**
     * 批量删除收入管理
     * 
     * @param incomeIds 需要删除的收入管理主键
     * @return 结果
     */
    @Override
    public int deleteAIncomesByIncomeIds(Long[] incomeIds)
    {
        return aIncomesMapper.deleteAIncomesByIncomeIds(incomeIds);
    }

    /**
     * 删除收入管理信息
     * 
     * @param incomeId 收入管理主键
     * @return 结果
     */
    @Override
    public int deleteAIncomesByIncomeId(Long incomeId)
    {
        return aIncomesMapper.deleteAIncomesByIncomeId(incomeId);
    }
}
