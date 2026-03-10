package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.UsRoles;

/**
 * 角色管理Service接口
 * 
 * @author managementor
 * @date 2025-04-23
 */
public interface IUsRolesService 
{
    /**
     * 查询角色管理
     * 
     * @param roleId 角色管理主键
     * @return 角色管理
     */
    public UsRoles selectUsRolesByRoleId(Long roleId);

    /**
     * 查询角色管理列表
     * 
     * @param usRoles 角色管理
     * @return 角色管理集合
     */
    public List<UsRoles> selectUsRolesList(UsRoles usRoles);

    /**
     * 新增角色管理
     * 
     * @param usRoles 角色管理
     * @return 结果
     */
    public int insertUsRoles(UsRoles usRoles);

    /**
     * 修改角色管理
     * 
     * @param usRoles 角色管理
     * @return 结果
     */
    public int updateUsRoles(UsRoles usRoles);

    /**
     * 批量删除角色管理
     * 
     * @param roleIds 需要删除的角色管理主键集合
     * @return 结果
     */
    public int deleteUsRolesByRoleIds(Long[] roleIds);

    /**
     * 删除角色管理信息
     * 
     * @param roleId 角色管理主键
     * @return 结果
     */
    public int deleteUsRolesByRoleId(Long roleId);
}
