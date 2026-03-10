package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.APerformanceMapper;
import com.managementor.Anime.domain.APerformance;
import com.managementor.Anime.service.IAPerformanceService;

/**
 * 表演管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class APerformanceServiceImpl implements IAPerformanceService 
{
    @Autowired
    private APerformanceMapper aPerformanceMapper;

    /**
     * 查询表演管理
     * 
     * @param performanceId 表演管理主键
     * @return 表演管理
     */
    @Override
    public APerformance selectAPerformanceByPerformanceId(Long performanceId)
    {
        return aPerformanceMapper.selectAPerformanceByPerformanceId(performanceId);
    }

    /**
     * 查询表演管理列表
     * 
     * @param aPerformance 表演管理
     * @return 表演管理
     */
    @Override
    public List<APerformance> selectAPerformanceList(APerformance aPerformance)
    {
        return aPerformanceMapper.selectAPerformanceList(aPerformance);
    }

    /**
     * 新增表演管理
     * 
     * @param aPerformance 表演管理
     * @return 结果
     */
    @Override
    public int insertAPerformance(APerformance aPerformance)
    {
        aPerformance.setCreateTime(DateUtils.getNowDate());
        return aPerformanceMapper.insertAPerformance(aPerformance);
    }

    /**
     * 修改表演管理
     * 
     * @param aPerformance 表演管理
     * @return 结果
     */
    @Override
    public int updateAPerformance(APerformance aPerformance)
    {
        aPerformance.setUpdateTime(DateUtils.getNowDate());
        return aPerformanceMapper.updateAPerformance(aPerformance);
    }

    /**
     * 批量删除表演管理
     * 
     * @param performanceIds 需要删除的表演管理主键
     * @return 结果
     */
    @Override
    public int deleteAPerformanceByPerformanceIds(Long[] performanceIds)
    {
        return aPerformanceMapper.deleteAPerformanceByPerformanceIds(performanceIds);
    }

    /**
     * 删除表演管理信息
     * 
     * @param performanceId 表演管理主键
     * @return 结果
     */
    @Override
    public int deleteAPerformanceByPerformanceId(Long performanceId)
    {
        return aPerformanceMapper.deleteAPerformanceByPerformanceId(performanceId);
    }
}
