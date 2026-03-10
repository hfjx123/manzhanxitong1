package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.AStaffMapper;
import com.managementor.Anime.domain.AStaff;
import com.managementor.Anime.service.IAStaffService;

/**
 * 人员管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class AStaffServiceImpl implements IAStaffService 
{
    @Autowired
    private AStaffMapper aStaffMapper;

    /**
     * 查询人员管理
     * 
     * @param staffId 人员管理主键
     * @return 人员管理
     */
    @Override
    public AStaff selectAStaffByStaffId(Long staffId)
    {
        return aStaffMapper.selectAStaffByStaffId(staffId);
    }

    /**
     * 查询人员管理列表
     * 
     * @param aStaff 人员管理
     * @return 人员管理
     */
    @Override
    public List<AStaff> selectAStaffList(AStaff aStaff)
    {
        return aStaffMapper.selectAStaffList(aStaff);
    }

    /**
     * 新增人员管理
     * 
     * @param aStaff 人员管理
     * @return 结果
     */
    @Override
    public int insertAStaff(AStaff aStaff)
    {
        aStaff.setCreateTime(DateUtils.getNowDate());
        return aStaffMapper.insertAStaff(aStaff);
    }

    /**
     * 修改人员管理
     * 
     * @param aStaff 人员管理
     * @return 结果
     */
    @Override
    public int updateAStaff(AStaff aStaff)
    {
        aStaff.setUpdateTime(DateUtils.getNowDate());
        return aStaffMapper.updateAStaff(aStaff);
    }

    /**
     * 批量删除人员管理
     * 
     * @param staffIds 需要删除的人员管理主键
     * @return 结果
     */
    @Override
    public int deleteAStaffByStaffIds(Long[] staffIds)
    {
        return aStaffMapper.deleteAStaffByStaffIds(staffIds);
    }

    /**
     * 删除人员管理信息
     * 
     * @param staffId 人员管理主键
     * @return 结果
     */
    @Override
    public int deleteAStaffByStaffId(Long staffId)
    {
        return aStaffMapper.deleteAStaffByStaffId(staffId);
    }
}
