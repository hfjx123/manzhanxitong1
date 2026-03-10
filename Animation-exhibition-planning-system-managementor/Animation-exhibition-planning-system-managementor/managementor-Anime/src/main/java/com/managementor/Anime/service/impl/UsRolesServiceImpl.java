package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.UsRolesMapper;
import com.managementor.Anime.domain.UsRoles;
import com.managementor.Anime.service.IUsRolesService;

/**
 * 角色管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-23
 */
@Service
public class UsRolesServiceImpl implements IUsRolesService 
{
    @Autowired
    private UsRolesMapper usRolesMapper;

    /**
     * 查询角色管理
     * 
     * @param roleId 角色管理主键
     * @return 角色管理
     */
    @Override
    public UsRoles selectUsRolesByRoleId(Long roleId)
    {
        return usRolesMapper.selectUsRolesByRoleId(roleId);
    }

    /**
     * 查询角色管理列表
     * 
     * @param usRoles 角色管理
     * @return 角色管理
     */
    @Override
    public List<UsRoles> selectUsRolesList(UsRoles usRoles)
    {
        return usRolesMapper.selectUsRolesList(usRoles);
    }

    /**
     * 新增角色管理
     * 
     * @param usRoles 角色管理
     * @return 结果
     */
    @Override
    public int insertUsRoles(UsRoles usRoles)
    {
        usRoles.setCreateTime(DateUtils.getNowDate());
        return usRolesMapper.insertUsRoles(usRoles);
    }

    /**
     * 修改角色管理
     * 
     * @param usRoles 角色管理
     * @return 结果
     */
    @Override
    public int updateUsRoles(UsRoles usRoles)
    {
        usRoles.setUpdateTime(DateUtils.getNowDate());
        return usRolesMapper.updateUsRoles(usRoles);
    }

    /**
     * 批量删除角色管理
     * 
     * @param roleIds 需要删除的角色管理主键
     * @return 结果
     */
    @Override
    public int deleteUsRolesByRoleIds(Long[] roleIds)
    {
        return usRolesMapper.deleteUsRolesByRoleIds(roleIds);
    }

    /**
     * 删除角色管理信息
     * 
     * @param roleId 角色管理主键
     * @return 结果
     */
    @Override
    public int deleteUsRolesByRoleId(Long roleId)
    {
        return usRolesMapper.deleteUsRolesByRoleId(roleId);
    }
}
