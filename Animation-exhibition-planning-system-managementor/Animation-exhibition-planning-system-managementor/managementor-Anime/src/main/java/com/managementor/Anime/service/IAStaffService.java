package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.AStaff;

/**
 * 人员管理Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IAStaffService 
{
    /**
     * 查询人员管理
     * 
     * @param staffId 人员管理主键
     * @return 人员管理
     */
    public AStaff selectAStaffByStaffId(Long staffId);

    /**
     * 查询人员管理列表
     * 
     * @param aStaff 人员管理
     * @return 人员管理集合
     */
    public List<AStaff> selectAStaffList(AStaff aStaff);

    /**
     * 新增人员管理
     * 
     * @param aStaff 人员管理
     * @return 结果
     */
    public int insertAStaff(AStaff aStaff);

    /**
     * 修改人员管理
     * 
     * @param aStaff 人员管理
     * @return 结果
     */
    public int updateAStaff(AStaff aStaff);

    /**
     * 批量删除人员管理
     * 
     * @param staffIds 需要删除的人员管理主键集合
     * @return 结果
     */
    public int deleteAStaffByStaffIds(Long[] staffIds);

    /**
     * 删除人员管理信息
     * 
     * @param staffId 人员管理主键
     * @return 结果
     */
    public int deleteAStaffByStaffId(Long staffId);
}
