package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.UsAccountRoles;

/**
 * 用户角色关联Service接口
 * 
 * @author managementor
 * @date 2025-04-23
 */
public interface IUsAccountRolesService 
{
    /**
     * 查询用户角色关联
     * 
     * @param id 用户角色关联主键
     * @return 用户角色关联
     */
    public UsAccountRoles selectUsAccountRolesById(Long id);

    /**
     * 查询用户角色关联列表
     * 
     * @param usAccountRoles 用户角色关联
     * @return 用户角色关联集合
     */
    public List<UsAccountRoles> selectUsAccountRolesList(UsAccountRoles usAccountRoles);

    /**
     * 新增用户角色关联
     * 
     * @param usAccountRoles 用户角色关联
     * @return 结果
     */
    public int insertUsAccountRoles(UsAccountRoles usAccountRoles);

    /**
     * 修改用户角色关联
     * 
     * @param usAccountRoles 用户角色关联
     * @return 结果
     */
    public int updateUsAccountRoles(UsAccountRoles usAccountRoles);

    /**
     * 批量删除用户角色关联
     * 
     * @param ids 需要删除的用户角色关联主键集合
     * @return 结果
     */
    public int deleteUsAccountRolesByIds(Long[] ids);

    /**
     * 删除用户角色关联信息
     * 
     * @param id 用户角色关联主键
     * @return 结果
     */
    public int deleteUsAccountRolesById(Long id);
}
