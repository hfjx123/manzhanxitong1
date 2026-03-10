package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.ACompetitions;

/**
 * 比赛管理Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IACompetitionsService 
{
    /**
     * 查询比赛管理
     * 
     * @param competitionId 比赛管理主键
     * @return 比赛管理
     */
    public ACompetitions selectACompetitionsByCompetitionId(Long competitionId);

    /**
     * 查询比赛管理列表
     * 
     * @param aCompetitions 比赛管理
     * @return 比赛管理集合
     */
    public List<ACompetitions> selectACompetitionsList(ACompetitions aCompetitions);

    /**
     * 新增比赛管理
     * 
     * @param aCompetitions 比赛管理
     * @return 结果
     */
    public int insertACompetitions(ACompetitions aCompetitions);

    /**
     * 修改比赛管理
     * 
     * @param aCompetitions 比赛管理
     * @return 结果
     */
    public int updateACompetitions(ACompetitions aCompetitions);

    /**
     * 批量删除比赛管理
     * 
     * @param competitionIds 需要删除的比赛管理主键集合
     * @return 结果
     */
    public int deleteACompetitionsByCompetitionIds(Long[] competitionIds);

    /**
     * 删除比赛管理信息
     * 
     * @param competitionId 比赛管理主键
     * @return 结果
     */
    public int deleteACompetitionsByCompetitionId(Long competitionId);
}
