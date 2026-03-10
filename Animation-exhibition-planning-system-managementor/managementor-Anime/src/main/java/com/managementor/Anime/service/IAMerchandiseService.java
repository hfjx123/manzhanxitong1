package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.AMerchandise;

/**
 * 动漫周边Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IAMerchandiseService 
{
    /**
     * 查询动漫周边
     * 
     * @param merchId 动漫周边主键
     * @return 动漫周边
     */
    public AMerchandise selectAMerchandiseByMerchId(Long merchId);

    /**
     * 查询动漫周边列表
     * 
     * @param aMerchandise 动漫周边
     * @return 动漫周边集合
     */
    public List<AMerchandise> selectAMerchandiseList(AMerchandise aMerchandise);

    /**
     * 新增动漫周边
     * 
     * @param aMerchandise 动漫周边
     * @return 结果
     */
    public int insertAMerchandise(AMerchandise aMerchandise);

    /**
     * 修改动漫周边
     * 
     * @param aMerchandise 动漫周边
     * @return 结果
     */
    public int updateAMerchandise(AMerchandise aMerchandise);

    /**
     * 批量删除动漫周边
     * 
     * @param merchIds 需要删除的动漫周边主键集合
     * @return 结果
     */
    public int deleteAMerchandiseByMerchIds(Long[] merchIds);

    /**
     * 删除动漫周边信息
     * 
     * @param merchId 动漫周边主键
     * @return 结果
     */
    public int deleteAMerchandiseByMerchId(Long merchId);
}
