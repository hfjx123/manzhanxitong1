package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.UsAccount;

/**
 * 用户账号Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IUsAccountService 
{
    /**
     * 查询用户账号
     * 
     * @param accountId 用户账号主键
     * @return 用户账号
     */
    public UsAccount selectUsAccountByAccountId(Long accountId);

    /**
     * 查询用户账号列表
     * 
     * @param usAccount 用户账号
     * @return 用户账号集合
     */
    public List<UsAccount> selectUsAccountList(UsAccount usAccount);

    /**
     * 新增用户账号
     * 
     * @param usAccount 用户账号
     * @return 结果
     */
    public int insertUsAccount(UsAccount usAccount);

    /**
     * 修改用户账号
     * 
     * @param usAccount 用户账号
     * @return 结果
     */
    public int updateUsAccount(UsAccount usAccount);

    /**
     * 批量删除用户账号
     * 
     * @param accountIds 需要删除的用户账号主键集合
     * @return 结果
     */
    public int deleteUsAccountByAccountIds(Long[] accountIds);

    /**
     * 删除用户账号信息
     * 
     * @param accountId 用户账号主键
     * @return 结果
     */
    public int deleteUsAccountByAccountId(Long accountId);
}
