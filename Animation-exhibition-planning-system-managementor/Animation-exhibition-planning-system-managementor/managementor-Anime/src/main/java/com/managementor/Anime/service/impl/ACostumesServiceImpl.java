package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ACostumesMapper;
import com.managementor.Anime.domain.ACostumes;
import com.managementor.Anime.service.IACostumesService;

/**
 * 动漫服饰Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ACostumesServiceImpl implements IACostumesService 
{
    @Autowired
    private ACostumesMapper aCostumesMapper;

    /**
     * 查询动漫服饰
     * 
     * @param costumeId 动漫服饰主键
     * @return 动漫服饰
     */
    @Override
    public ACostumes selectACostumesByCostumeId(Long costumeId)
    {
        return aCostumesMapper.selectACostumesByCostumeId(costumeId);
    }

    /**
     * 查询动漫服饰列表
     * 
     * @param aCostumes 动漫服饰
     * @return 动漫服饰
     */
    @Override
    public List<ACostumes> selectACostumesList(ACostumes aCostumes)
    {
        return aCostumesMapper.selectACostumesList(aCostumes);
    }

    /**
     * 新增动漫服饰
     * 
     * @param aCostumes 动漫服饰
     * @return 结果
     */
    @Override
    public int insertACostumes(ACostumes aCostumes)
    {
        aCostumes.setCreateTime(DateUtils.getNowDate());
        return aCostumesMapper.insertACostumes(aCostumes);
    }

    /**
     * 修改动漫服饰
     * 
     * @param aCostumes 动漫服饰
     * @return 结果
     */
    @Override
    public int updateACostumes(ACostumes aCostumes)
    {
        aCostumes.setUpdateTime(DateUtils.getNowDate());
        return aCostumesMapper.updateACostumes(aCostumes);
    }

    /**
     * 批量删除动漫服饰
     * 
     * @param costumeIds 需要删除的动漫服饰主键
     * @return 结果
     */
    @Override
    public int deleteACostumesByCostumeIds(Long[] costumeIds)
    {
        return aCostumesMapper.deleteACostumesByCostumeIds(costumeIds);
    }

    /**
     * 删除动漫服饰信息
     * 
     * @param costumeId 动漫服饰主键
     * @return 结果
     */
    @Override
    public int deleteACostumesByCostumeId(Long costumeId)
    {
        return aCostumesMapper.deleteACostumesByCostumeId(costumeId);
    }
}
