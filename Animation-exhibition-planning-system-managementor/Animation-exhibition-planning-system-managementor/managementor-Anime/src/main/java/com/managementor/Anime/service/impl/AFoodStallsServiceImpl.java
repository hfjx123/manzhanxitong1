package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.AFoodStallsMapper;
import com.managementor.Anime.domain.AFoodStalls;
import com.managementor.Anime.service.IAFoodStallsService;

/**
 * 餐饮管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class AFoodStallsServiceImpl implements IAFoodStallsService 
{
    @Autowired
    private AFoodStallsMapper aFoodStallsMapper;

    /**
     * 查询餐饮管理
     * 
     * @param stallId 餐饮管理主键
     * @return 餐饮管理
     */
    @Override
    public AFoodStalls selectAFoodStallsByStallId(Long stallId)
    {
        return aFoodStallsMapper.selectAFoodStallsByStallId(stallId);
    }

    /**
     * 查询餐饮管理列表
     * 
     * @param aFoodStalls 餐饮管理
     * @return 餐饮管理
     */
    @Override
    public List<AFoodStalls> selectAFoodStallsList(AFoodStalls aFoodStalls)
    {
        return aFoodStallsMapper.selectAFoodStallsList(aFoodStalls);
    }

    /**
     * 新增餐饮管理
     * 
     * @param aFoodStalls 餐饮管理
     * @return 结果
     */
    @Override
    public int insertAFoodStalls(AFoodStalls aFoodStalls)
    {
        aFoodStalls.setCreateTime(DateUtils.getNowDate());
        return aFoodStallsMapper.insertAFoodStalls(aFoodStalls);
    }

    /**
     * 修改餐饮管理
     * 
     * @param aFoodStalls 餐饮管理
     * @return 结果
     */
    @Override
    public int updateAFoodStalls(AFoodStalls aFoodStalls)
    {
        aFoodStalls.setUpdateTime(DateUtils.getNowDate());
        return aFoodStallsMapper.updateAFoodStalls(aFoodStalls);
    }

    /**
     * 批量删除餐饮管理
     * 
     * @param stallIds 需要删除的餐饮管理主键
     * @return 结果
     */
    @Override
    public int deleteAFoodStallsByStallIds(Long[] stallIds)
    {
        return aFoodStallsMapper.deleteAFoodStallsByStallIds(stallIds);
    }

    /**
     * 删除餐饮管理信息
     * 
     * @param stallId 餐饮管理主键
     * @return 结果
     */
    @Override
    public int deleteAFoodStallsByStallId(Long stallId)
    {
        return aFoodStallsMapper.deleteAFoodStallsByStallId(stallId);
    }
}
