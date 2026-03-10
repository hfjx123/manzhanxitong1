package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ACompetitionsMapper;
import com.managementor.Anime.domain.ACompetitions;
import com.managementor.Anime.service.IACompetitionsService;

/**
 * 比赛管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ACompetitionsServiceImpl implements IACompetitionsService 
{
    @Autowired
    private ACompetitionsMapper aCompetitionsMapper;

    /**
     * 查询比赛管理
     * 
     * @param competitionId 比赛管理主键
     * @return 比赛管理
     */
    @Override
    public ACompetitions selectACompetitionsByCompetitionId(Long competitionId)
    {
        return aCompetitionsMapper.selectACompetitionsByCompetitionId(competitionId);
    }

    /**
     * 查询比赛管理列表
     * 
     * @param aCompetitions 比赛管理
     * @return 比赛管理
     */
    @Override
    public List<ACompetitions> selectACompetitionsList(ACompetitions aCompetitions)
    {
        return aCompetitionsMapper.selectACompetitionsList(aCompetitions);
    }

    /**
     * 新增比赛管理
     * 
     * @param aCompetitions 比赛管理
     * @return 结果
     */
    @Override
    public int insertACompetitions(ACompetitions aCompetitions)
    {
        aCompetitions.setCreateTime(DateUtils.getNowDate());
        return aCompetitionsMapper.insertACompetitions(aCompetitions);
    }

    /**
     * 修改比赛管理
     * 
     * @param aCompetitions 比赛管理
     * @return 结果
     */
    @Override
    public int updateACompetitions(ACompetitions aCompetitions)
    {
        aCompetitions.setUpdateTime(DateUtils.getNowDate());
        return aCompetitionsMapper.updateACompetitions(aCompetitions);
    }

    /**
     * 批量删除比赛管理
     * 
     * @param competitionIds 需要删除的比赛管理主键
     * @return 结果
     */
    @Override
    public int deleteACompetitionsByCompetitionIds(Long[] competitionIds)
    {
        return aCompetitionsMapper.deleteACompetitionsByCompetitionIds(competitionIds);
    }

    /**
     * 删除比赛管理信息
     * 
     * @param competitionId 比赛管理主键
     * @return 结果
     */
    @Override
    public int deleteACompetitionsByCompetitionId(Long competitionId)
    {
        return aCompetitionsMapper.deleteACompetitionsByCompetitionId(competitionId);
    }
}
