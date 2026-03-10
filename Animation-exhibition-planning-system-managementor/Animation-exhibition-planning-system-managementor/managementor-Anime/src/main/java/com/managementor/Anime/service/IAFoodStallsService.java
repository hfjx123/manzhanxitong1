package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.AFoodStalls;

/**
 * 餐饮管理Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IAFoodStallsService 
{
    /**
     * 查询餐饮管理
     * 
     * @param stallId 餐饮管理主键
     * @return 餐饮管理
     */
    public AFoodStalls selectAFoodStallsByStallId(Long stallId);

    /**
     * 查询餐饮管理列表
     * 
     * @param aFoodStalls 餐饮管理
     * @return 餐饮管理集合
     */
    public List<AFoodStalls> selectAFoodStallsList(AFoodStalls aFoodStalls);

    /**
     * 新增餐饮管理
     * 
     * @param aFoodStalls 餐饮管理
     * @return 结果
     */
    public int insertAFoodStalls(AFoodStalls aFoodStalls);

    /**
     * 修改餐饮管理
     * 
     * @param aFoodStalls 餐饮管理
     * @return 结果
     */
    public int updateAFoodStalls(AFoodStalls aFoodStalls);

    /**
     * 批量删除餐饮管理
     * 
     * @param stallIds 需要删除的餐饮管理主键集合
     * @return 结果
     */
    public int deleteAFoodStallsByStallIds(Long[] stallIds);

    /**
     * 删除餐饮管理信息
     * 
     * @param stallId 餐饮管理主键
     * @return 结果
     */
    public int deleteAFoodStallsByStallId(Long stallId);
}
