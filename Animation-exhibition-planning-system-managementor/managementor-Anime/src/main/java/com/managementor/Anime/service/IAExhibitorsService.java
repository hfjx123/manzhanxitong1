package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.AExhibitors;

/**
 * 参展商信息Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IAExhibitorsService 
{
    /**
     * 查询参展商信息
     * 
     * @param exhibitorId 参展商信息主键
     * @return 参展商信息
     */
    public AExhibitors selectAExhibitorsByExhibitorId(Long exhibitorId);

    /**
     * 查询参展商信息列表
     * 
     * @param aExhibitors 参展商信息
     * @return 参展商信息集合
     */
    public List<AExhibitors> selectAExhibitorsList(AExhibitors aExhibitors);

    /**
     * 新增参展商信息
     * 
     * @param aExhibitors 参展商信息
     * @return 结果
     */
    public int insertAExhibitors(AExhibitors aExhibitors);

    /**
     * 修改参展商信息
     * 
     * @param aExhibitors 参展商信息
     * @return 结果
     */
    public int updateAExhibitors(AExhibitors aExhibitors);

    /**
     * 批量删除参展商信息
     * 
     * @param exhibitorIds 需要删除的参展商信息主键集合
     * @return 结果
     */
    public int deleteAExhibitorsByExhibitorIds(Long[] exhibitorIds);

    /**
     * 删除参展商信息信息
     * 
     * @param exhibitorId 参展商信息主键
     * @return 结果
     */
    public int deleteAExhibitorsByExhibitorId(Long exhibitorId);
}
