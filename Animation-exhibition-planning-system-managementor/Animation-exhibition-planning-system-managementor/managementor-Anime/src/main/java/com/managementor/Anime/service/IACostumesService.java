package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.ACostumes;

/**
 * 动漫服饰Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IACostumesService 
{
    /**
     * 查询动漫服饰
     * 
     * @param costumeId 动漫服饰主键
     * @return 动漫服饰
     */
    public ACostumes selectACostumesByCostumeId(Long costumeId);

    /**
     * 查询动漫服饰列表
     * 
     * @param aCostumes 动漫服饰
     * @return 动漫服饰集合
     */
    public List<ACostumes> selectACostumesList(ACostumes aCostumes);

    /**
     * 新增动漫服饰
     * 
     * @param aCostumes 动漫服饰
     * @return 结果
     */
    public int insertACostumes(ACostumes aCostumes);

    /**
     * 修改动漫服饰
     * 
     * @param aCostumes 动漫服饰
     * @return 结果
     */
    public int updateACostumes(ACostumes aCostumes);

    /**
     * 批量删除动漫服饰
     * 
     * @param costumeIds 需要删除的动漫服饰主键集合
     * @return 结果
     */
    public int deleteACostumesByCostumeIds(Long[] costumeIds);

    /**
     * 删除动漫服饰信息
     * 
     * @param costumeId 动漫服饰主键
     * @return 结果
     */
    public int deleteACostumesByCostumeId(Long costumeId);
}
