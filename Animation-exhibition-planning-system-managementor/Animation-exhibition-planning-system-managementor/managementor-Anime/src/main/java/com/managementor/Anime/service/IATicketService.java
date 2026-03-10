package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.ATicket;

/**
 * 门票管理Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IATicketService 
{
    /**
     * 查询门票管理
     * 
     * @param ticketId 门票管理主键
     * @return 门票管理
     */
    public ATicket selectATicketByTicketId(Long ticketId);

    /**
     * 查询门票管理列表
     * 
     * @param aTicket 门票管理
     * @return 门票管理集合
     */
    public List<ATicket> selectATicketList(ATicket aTicket);

    /**
     * 新增门票管理
     * 
     * @param aTicket 门票管理
     * @return 结果
     */
    public int insertATicket(ATicket aTicket);

    /**
     * 修改门票管理
     * 
     * @param aTicket 门票管理
     * @return 结果
     */
    public int updateATicket(ATicket aTicket);

    /**
     * 批量删除门票管理
     * 
     * @param ticketIds 需要删除的门票管理主键集合
     * @return 结果
     */
    public int deleteATicketByTicketIds(Long[] ticketIds);

    /**
     * 删除门票管理信息
     * 
     * @param ticketId 门票管理主键
     * @return 结果
     */
    public int deleteATicketByTicketId(Long ticketId);
}
