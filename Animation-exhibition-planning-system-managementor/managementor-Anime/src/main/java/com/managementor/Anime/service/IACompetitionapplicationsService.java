package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.ACompetitionapplications;

/**
 * 比赛申请Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IACompetitionapplicationsService 
{
    /**
     * 查询比赛申请
     * 
     * @param applicationId 比赛申请主键
     * @return 比赛申请
     */
    public ACompetitionapplications selectACompetitionapplicationsByApplicationId(Long applicationId);

    /**
     * 查询比赛申请列表
     * 
     * @param aCompetitionapplications 比赛申请
     * @return 比赛申请集合
     */
    public List<ACompetitionapplications> selectACompetitionapplicationsList(ACompetitionapplications aCompetitionapplications);

    /**
     * 新增比赛申请
     * 
     * @param aCompetitionapplications 比赛申请
     * @return 结果
     */
    public int insertACompetitionapplications(ACompetitionapplications aCompetitionapplications);

    /**
     * 修改比赛申请
     * 
     * @param aCompetitionapplications 比赛申请
     * @return 结果
     */
    public int updateACompetitionapplications(ACompetitionapplications aCompetitionapplications);

    /**
     * 批量删除比赛申请
     * 
     * @param applicationIds 需要删除的比赛申请主键集合
     * @return 结果
     */
    public int deleteACompetitionapplicationsByApplicationIds(Long[] applicationIds);

    /**
     * 删除比赛申请信息
     * 
     * @param applicationId 比赛申请主键
     * @return 结果
     */
    public int deleteACompetitionapplicationsByApplicationId(Long applicationId);
}
