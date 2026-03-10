package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.AMerchandiseMapper;
import com.managementor.Anime.domain.AMerchandise;
import com.managementor.Anime.service.IAMerchandiseService;

/**
 * 动漫周边Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class AMerchandiseServiceImpl implements IAMerchandiseService 
{
    @Autowired
    private AMerchandiseMapper aMerchandiseMapper;

    /**
     * 查询动漫周边
     * 
     * @param merchId 动漫周边主键
     * @return 动漫周边
     */
    @Override
    public AMerchandise selectAMerchandiseByMerchId(Long merchId)
    {
        return aMerchandiseMapper.selectAMerchandiseByMerchId(merchId);
    }

    /**
     * 查询动漫周边列表
     * 
     * @param aMerchandise 动漫周边
     * @return 动漫周边
     */
    @Override
    public List<AMerchandise> selectAMerchandiseList(AMerchandise aMerchandise)
    {
        return aMerchandiseMapper.selectAMerchandiseList(aMerchandise);
    }

    /**
     * 新增动漫周边
     * 
     * @param aMerchandise 动漫周边
     * @return 结果
     */
    @Override
    public int insertAMerchandise(AMerchandise aMerchandise)
    {
        aMerchandise.setCreateTime(DateUtils.getNowDate());
        return aMerchandiseMapper.insertAMerchandise(aMerchandise);
    }

    /**
     * 修改动漫周边
     * 
     * @param aMerchandise 动漫周边
     * @return 结果
     */
    @Override
    public int updateAMerchandise(AMerchandise aMerchandise)
    {
        aMerchandise.setUpdateTime(DateUtils.getNowDate());
        return aMerchandiseMapper.updateAMerchandise(aMerchandise);
    }

    /**
     * 批量删除动漫周边
     * 
     * @param merchIds 需要删除的动漫周边主键
     * @return 结果
     */
    @Override
    public int deleteAMerchandiseByMerchIds(Long[] merchIds)
    {
        return aMerchandiseMapper.deleteAMerchandiseByMerchIds(merchIds);
    }

    /**
     * 删除动漫周边信息
     * 
     * @param merchId 动漫周边主键
     * @return 结果
     */
    @Override
    public int deleteAMerchandiseByMerchId(Long merchId)
    {
        return aMerchandiseMapper.deleteAMerchandiseByMerchId(merchId);
    }
}
