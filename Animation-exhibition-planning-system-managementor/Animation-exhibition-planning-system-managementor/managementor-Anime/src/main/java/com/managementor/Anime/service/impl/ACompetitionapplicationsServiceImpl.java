package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ACompetitionapplicationsMapper;
import com.managementor.Anime.domain.ACompetitionapplications;
import com.managementor.Anime.service.IACompetitionapplicationsService;

/**
 * 比赛申请Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ACompetitionapplicationsServiceImpl implements IACompetitionapplicationsService 
{
    @Autowired
    private ACompetitionapplicationsMapper aCompetitionapplicationsMapper;

    /**
     * 查询比赛申请
     * 
     * @param applicationId 比赛申请主键
     * @return 比赛申请
     */
    @Override
    public ACompetitionapplications selectACompetitionapplicationsByApplicationId(Long applicationId)
    {
        return aCompetitionapplicationsMapper.selectACompetitionapplicationsByApplicationId(applicationId);
    }

    /**
     * 查询比赛申请列表
     * 
     * @param aCompetitionapplications 比赛申请
     * @return 比赛申请
     */
    @Override
    public List<ACompetitionapplications> selectACompetitionapplicationsList(ACompetitionapplications aCompetitionapplications)
    {
        return aCompetitionapplicationsMapper.selectACompetitionapplicationsList(aCompetitionapplications);
    }

    /**
     * 新增比赛申请
     * 
     * @param aCompetitionapplications 比赛申请
     * @return 结果
     */
    @Override
    public int insertACompetitionapplications(ACompetitionapplications aCompetitionapplications)
    {
        aCompetitionapplications.setCreateTime(DateUtils.getNowDate());
        return aCompetitionapplicationsMapper.insertACompetitionapplications(aCompetitionapplications);
    }

    /**
     * 修改比赛申请
     * 
     * @param aCompetitionapplications 比赛申请
     * @return 结果
     */
    @Override
    public int updateACompetitionapplications(ACompetitionapplications aCompetitionapplications)
    {
        aCompetitionapplications.setUpdateTime(DateUtils.getNowDate());
        return aCompetitionapplicationsMapper.updateACompetitionapplications(aCompetitionapplications);
    }

    /**
     * 批量删除比赛申请
     * 
     * @param applicationIds 需要删除的比赛申请主键
     * @return 结果
     */
    @Override
    public int deleteACompetitionapplicationsByApplicationIds(Long[] applicationIds)
    {
        return aCompetitionapplicationsMapper.deleteACompetitionapplicationsByApplicationIds(applicationIds);
    }

    /**
     * 删除比赛申请信息
     * 
     * @param applicationId 比赛申请主键
     * @return 结果
     */
    @Override
    public int deleteACompetitionapplicationsByApplicationId(Long applicationId)
    {
        return aCompetitionapplicationsMapper.deleteACompetitionapplicationsByApplicationId(applicationId);
    }
}
