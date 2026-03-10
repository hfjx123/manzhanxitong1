package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.ABoothApplications;

/**
 * 展位申请Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IABoothApplicationsService 
{
    /**
     * 查询展位申请
     * 
     * @param applicationId 展位申请主键
     * @return 展位申请
     */
    public ABoothApplications selectABoothApplicationsByApplicationId(Long applicationId);

    /**
     * 查询展位申请列表
     * 
     * @param aBoothApplications 展位申请
     * @return 展位申请集合
     */
    public List<ABoothApplications> selectABoothApplicationsList(ABoothApplications aBoothApplications);

    /**
     * 新增展位申请
     * 
     * @param aBoothApplications 展位申请
     * @return 结果
     */
    public int insertABoothApplications(ABoothApplications aBoothApplications);

    /**
     * 修改展位申请
     * 
     * @param aBoothApplications 展位申请
     * @return 结果
     */
    public int updateABoothApplications(ABoothApplications aBoothApplications);

    /**
     * 批量删除展位申请
     * 
     * @param applicationIds 需要删除的展位申请主键集合
     * @return 结果
     */
    public int deleteABoothApplicationsByApplicationIds(Long[] applicationIds);

    /**
     * 删除展位申请信息
     * 
     * @param applicationId 展位申请主键
     * @return 结果
     */
    public int deleteABoothApplicationsByApplicationId(Long applicationId);
}
