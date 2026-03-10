package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.ALotteries;

/**
 * 抽奖活动Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IALotteriesService 
{
    /**
     * 查询抽奖活动
     * 
     * @param lotteryId 抽奖活动主键
     * @return 抽奖活动
     */
    public ALotteries selectALotteriesByLotteryId(Long lotteryId);

    /**
     * 查询抽奖活动列表
     * 
     * @param aLotteries 抽奖活动
     * @return 抽奖活动集合
     */
    public List<ALotteries> selectALotteriesList(ALotteries aLotteries);

    /**
     * 新增抽奖活动
     * 
     * @param aLotteries 抽奖活动
     * @return 结果
     */
    public int insertALotteries(ALotteries aLotteries);

    /**
     * 修改抽奖活动
     * 
     * @param aLotteries 抽奖活动
     * @return 结果
     */
    public int updateALotteries(ALotteries aLotteries);

    /**
     * 批量删除抽奖活动
     * 
     * @param lotteryIds 需要删除的抽奖活动主键集合
     * @return 结果
     */
    public int deleteALotteriesByLotteryIds(Long[] lotteryIds);

    /**
     * 删除抽奖活动信息
     * 
     * @param lotteryId 抽奖活动主键
     * @return 结果
     */
    public int deleteALotteriesByLotteryId(Long lotteryId);
}
