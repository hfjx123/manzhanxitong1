package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ABoothsMapper;
import com.managementor.Anime.domain.ABooths;
import com.managementor.Anime.service.IABoothsService;

/**
 * 展位管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ABoothsServiceImpl implements IABoothsService 
{
    @Autowired
    private ABoothsMapper aBoothsMapper;

    /**
     * 查询展位管理
     * 
     * @param boothId 展位管理主键
     * @return 展位管理
     */
    @Override
    public ABooths selectABoothsByBoothId(Long boothId)
    {
        return aBoothsMapper.selectABoothsByBoothId(boothId);
    }

    /**
     * 查询展位管理列表
     * 
     * @param aBooths 展位管理
     * @return 展位管理
     */
    @Override
    public List<ABooths> selectABoothsList(ABooths aBooths)
    {
        return aBoothsMapper.selectABoothsList(aBooths);
    }

    /**
     * 新增展位管理
     * 
     * @param aBooths 展位管理
     * @return 结果
     */
    @Override
    public int insertABooths(ABooths aBooths)
    {
        aBooths.setCreateTime(DateUtils.getNowDate());
        return aBoothsMapper.insertABooths(aBooths);
    }

    /**
     * 修改展位管理
     * 
     * @param aBooths 展位管理
     * @return 结果
     */
    @Override
    public int updateABooths(ABooths aBooths)
    {
        aBooths.setUpdateTime(DateUtils.getNowDate());
        return aBoothsMapper.updateABooths(aBooths);
    }

    /**
     * 批量删除展位管理
     * 
     * @param boothIds 需要删除的展位管理主键
     * @return 结果
     */
    @Override
    public int deleteABoothsByBoothIds(Long[] boothIds)
    {
        return aBoothsMapper.deleteABoothsByBoothIds(boothIds);
    }

    /**
     * 删除展位管理信息
     * 
     * @param boothId 展位管理主键
     * @return 结果
     */
    @Override
    public int deleteABoothsByBoothId(Long boothId)
    {
        return aBoothsMapper.deleteABoothsByBoothId(boothId);
    }
}
