package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.UsMessage;

/**
 * 用户信息Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IUsMessageService 
{
    /**
     * 查询用户信息
     * 
     * @param messageId 用户信息主键
     * @return 用户信息
     */
    public UsMessage selectUsMessageByMessageId(Long messageId);

    /**
     * 查询用户信息列表
     * 
     * @param usMessage 用户信息
     * @return 用户信息集合
     */
    public List<UsMessage> selectUsMessageList(UsMessage usMessage);

    /**
     * 新增用户信息
     * 
     * @param usMessage 用户信息
     * @return 结果
     */
    public int insertUsMessage(UsMessage usMessage);

    /**
     * 修改用户信息
     * 
     * @param usMessage 用户信息
     * @return 结果
     */
    public int updateUsMessage(UsMessage usMessage);

    /**
     * 批量删除用户信息
     * 
     * @param messageIds 需要删除的用户信息主键集合
     * @return 结果
     */
    public int deleteUsMessageByMessageIds(Long[] messageIds);

    /**
     * 删除用户信息信息
     * 
     * @param messageId 用户信息主键
     * @return 结果
     */
    public int deleteUsMessageByMessageId(Long messageId);
}
