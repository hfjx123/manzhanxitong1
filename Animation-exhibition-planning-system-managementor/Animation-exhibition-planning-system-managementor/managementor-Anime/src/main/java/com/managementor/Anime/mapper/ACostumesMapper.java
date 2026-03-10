package com.managementor.Anime.mapper;

import java.util.List;
import com.managementor.Anime.domain.ACostumes;

/**
 * 动漫服饰Mapper接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface ACostumesMapper 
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
     * 删除动漫服饰
     * 
     * @param costumeId 动漫服饰主键
     * @return 结果
     */
    public int deleteACostumesByCostumeId(Long costumeId);

    /**
     * 批量删除动漫服饰
     * 
     * @param costumeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteACostumesByCostumeIds(Long[] costumeIds);
}
