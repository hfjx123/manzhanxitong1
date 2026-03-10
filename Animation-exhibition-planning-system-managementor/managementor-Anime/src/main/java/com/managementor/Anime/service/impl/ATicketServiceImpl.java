package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ATicketMapper;
import com.managementor.Anime.domain.ATicket;
import com.managementor.Anime.service.IATicketService;

/**
 * 门票管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ATicketServiceImpl implements IATicketService 
{
    @Autowired
    private ATicketMapper aTicketMapper;

    /**
     * 查询门票管理
     * 
     * @param ticketId 门票管理主键
     * @return 门票管理
     */
    @Override
    public ATicket selectATicketByTicketId(Long ticketId)
    {
        return aTicketMapper.selectATicketByTicketId(ticketId);
    }

    /**
     * 查询门票管理列表
     * 
     * @param aTicket 门票管理
     * @return 门票管理
     */
    @Override
    public List<ATicket> selectATicketList(ATicket aTicket)
    {
        return aTicketMapper.selectATicketList(aTicket);
    }

    /**
     * 新增门票管理
     * 
     * @param aTicket 门票管理
     * @return 结果
     */
    @Override
    public int insertATicket(ATicket aTicket)
    {
        aTicket.setCreateTime(DateUtils.getNowDate());
        return aTicketMapper.insertATicket(aTicket);
    }

    /**
     * 修改门票管理
     * 
     * @param aTicket 门票管理
     * @return 结果
     */
    @Override
    public int updateATicket(ATicket aTicket)
    {
        aTicket.setUpdateTime(DateUtils.getNowDate());
        return aTicketMapper.updateATicket(aTicket);
    }

    /**
     * 批量删除门票管理
     * 
     * @param ticketIds 需要删除的门票管理主键
     * @return 结果
     */
    @Override
    public int deleteATicketByTicketIds(Long[] ticketIds)
    {
        return aTicketMapper.deleteATicketByTicketIds(ticketIds);
    }

    /**
     * 删除门票管理信息
     * 
     * @param ticketId 门票管理主键
     * @return 结果
     */
    @Override
    public int deleteATicketByTicketId(Long ticketId)
    {
        return aTicketMapper.deleteATicketByTicketId(ticketId);
    }
}
