package com.managementor.Anime.mapper;

import java.util.List;
import com.managementor.Anime.domain.ABooths;

/**
 * 展位管理Mapper接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface ABoothsMapper 
{
    /**
     * 查询展位管理
     * 
     * @param boothId 展位管理主键
     * @return 展位管理
     */
    public ABooths selectABoothsByBoothId(Long boothId);

    /**
     * 查询展位管理列表
     * 
     * @param aBooths 展位管理
     * @return 展位管理集合
     */
    public List<ABooths> selectABoothsList(ABooths aBooths);

    /**
     * 新增展位管理
     * 
     * @param aBooths 展位管理
     * @return 结果
     */
    public int insertABooths(ABooths aBooths);

    /**
     * 修改展位管理
     * 
     * @param aBooths 展位管理
     * @return 结果
     */
    public int updateABooths(ABooths aBooths);

    /**
     * 删除展位管理
     * 
     * @param boothId 展位管理主键
     * @return 结果
     */
    public int deleteABoothsByBoothId(Long boothId);

    /**
     * 批量删除展位管理
     * 
     * @param boothIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteABoothsByBoothIds(Long[] boothIds);
}
