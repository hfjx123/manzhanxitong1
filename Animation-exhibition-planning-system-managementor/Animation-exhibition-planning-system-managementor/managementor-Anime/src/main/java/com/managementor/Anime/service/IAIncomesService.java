package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.AIncomes;

/**
 * 收入管理Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IAIncomesService 
{
    /**
     * 查询收入管理
     * 
     * @param incomeId 收入管理主键
     * @return 收入管理
     */
    public AIncomes selectAIncomesByIncomeId(Long incomeId);

    /**
     * 查询收入管理列表
     * 
     * @param aIncomes 收入管理
     * @return 收入管理集合
     */
    public List<AIncomes> selectAIncomesList(AIncomes aIncomes);

    /**
     * 新增收入管理
     * 
     * @param aIncomes 收入管理
     * @return 结果
     */
    public int insertAIncomes(AIncomes aIncomes);

    /**
     * 修改收入管理
     * 
     * @param aIncomes 收入管理
     * @return 结果
     */
    public int updateAIncomes(AIncomes aIncomes);

    /**
     * 批量删除收入管理
     * 
     * @param incomeIds 需要删除的收入管理主键集合
     * @return 结果
     */
    public int deleteAIncomesByIncomeIds(Long[] incomeIds);

    /**
     * 删除收入管理信息
     * 
     * @param incomeId 收入管理主键
     * @return 结果
     */
    public int deleteAIncomesByIncomeId(Long incomeId);
}
