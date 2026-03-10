package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.APerformance;

/**
 * 表演管理Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IAPerformanceService 
{
    /**
     * 查询表演管理
     * 
     * @param performanceId 表演管理主键
     * @return 表演管理
     */
    public APerformance selectAPerformanceByPerformanceId(Long performanceId);

    /**
     * 查询表演管理列表
     * 
     * @param aPerformance 表演管理
     * @return 表演管理集合
     */
    public List<APerformance> selectAPerformanceList(APerformance aPerformance);

    /**
     * 新增表演管理
     * 
     * @param aPerformance 表演管理
     * @return 结果
     */
    public int insertAPerformance(APerformance aPerformance);

    /**
     * 修改表演管理
     * 
     * @param aPerformance 表演管理
     * @return 结果
     */
    public int updateAPerformance(APerformance aPerformance);

    /**
     * 批量删除表演管理
     * 
     * @param performanceIds 需要删除的表演管理主键集合
     * @return 结果
     */
    public int deleteAPerformanceByPerformanceIds(Long[] performanceIds);

    /**
     * 删除表演管理信息
     * 
     * @param performanceId 表演管理主键
     * @return 结果
     */
    public int deleteAPerformanceByPerformanceId(Long performanceId);
}
