package com.managementor.Anime.mapper;

import java.util.List;
import com.managementor.Anime.domain.AStaff;

/**
 * 人员管理Mapper接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface AStaffMapper 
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
     * 删除人员管理
     * 
     * @param staffId 人员管理主键
     * @return 结果
     */
    public int deleteAStaffByStaffId(Long staffId);

    /**
     * 批量删除人员管理
     * 
     * @param staffIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAStaffByStaffIds(Long[] staffIds);
}
