package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ALotteriesMapper;
import com.managementor.Anime.domain.ALotteries;
import com.managementor.Anime.service.IALotteriesService;

/**
 * 抽奖活动Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ALotteriesServiceImpl implements IALotteriesService 
{
    @Autowired
    private ALotteriesMapper aLotteriesMapper;

    /**
     * 查询抽奖活动
     * 
     * @param lotteryId 抽奖活动主键
     * @return 抽奖活动
     */
    @Override
    public ALotteries selectALotteriesByLotteryId(Long lotteryId)
    {
        return aLotteriesMapper.selectALotteriesByLotteryId(lotteryId);
    }

    /**
     * 查询抽奖活动列表
     * 
     * @param aLotteries 抽奖活动
     * @return 抽奖活动
     */
    @Override
    public List<ALotteries> selectALotteriesList(ALotteries aLotteries)
    {
        return aLotteriesMapper.selectALotteriesList(aLotteries);
    }

    /**
     * 新增抽奖活动
     * 
     * @param aLotteries 抽奖活动
     * @return 结果
     */
    @Override
    public int insertALotteries(ALotteries aLotteries)
    {
        aLotteries.setCreateTime(DateUtils.getNowDate());
        return aLotteriesMapper.insertALotteries(aLotteries);
    }

    /**
     * 修改抽奖活动
     * 
     * @param aLotteries 抽奖活动
     * @return 结果
     */
    @Override
    public int updateALotteries(ALotteries aLotteries)
    {
        aLotteries.setUpdateTime(DateUtils.getNowDate());
        return aLotteriesMapper.updateALotteries(aLotteries);
    }

    /**
     * 批量删除抽奖活动
     * 
     * @param lotteryIds 需要删除的抽奖活动主键
     * @return 结果
     */
    @Override
    public int deleteALotteriesByLotteryIds(Long[] lotteryIds)
    {
        return aLotteriesMapper.deleteALotteriesByLotteryIds(lotteryIds);
    }

    /**
     * 删除抽奖活动信息
     * 
     * @param lotteryId 抽奖活动主键
     * @return 结果
     */
    @Override
    public int deleteALotteriesByLotteryId(Long lotteryId)
    {
        return aLotteriesMapper.deleteALotteriesByLotteryId(lotteryId);
    }
}
