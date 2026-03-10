package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ATicketOrdersMapper;
import com.managementor.Anime.domain.ATicketOrders;
import com.managementor.Anime.service.IATicketOrdersService;

/**
 * 门票订单Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ATicketOrdersServiceImpl implements IATicketOrdersService 
{
    @Autowired
    private ATicketOrdersMapper aTicketOrdersMapper;

    /**
     * 查询门票订单
     * 
     * @param orderId 门票订单主键
     * @return 门票订单
     */
    @Override
    public ATicketOrders selectATicketOrdersByOrderId(Long orderId)
    {
        return aTicketOrdersMapper.selectATicketOrdersByOrderId(orderId);
    }

    /**
     * 查询门票订单列表
     * 
     * @param aTicketOrders 门票订单
     * @return 门票订单
     */
    @Override
    public List<ATicketOrders> selectATicketOrdersList(ATicketOrders aTicketOrders)
    {
        return aTicketOrdersMapper.selectATicketOrdersList(aTicketOrders);
    }

    /**
     * 新增门票订单
     * 
     * @param aTicketOrders 门票订单
     * @return 结果
     */
    @Override
    public int insertATicketOrders(ATicketOrders aTicketOrders)
    {
        aTicketOrders.setCreateTime(DateUtils.getNowDate());
        return aTicketOrdersMapper.insertATicketOrders(aTicketOrders);
    }

    /**
     * 修改门票订单
     * 
     * @param aTicketOrders 门票订单
     * @return 结果
     */
    @Override
    public int updateATicketOrders(ATicketOrders aTicketOrders)
    {
        aTicketOrders.setUpdateTime(DateUtils.getNowDate());
        return aTicketOrdersMapper.updateATicketOrders(aTicketOrders);
    }

    /**
     * 批量删除门票订单
     * 
     * @param orderIds 需要删除的门票订单主键
     * @return 结果
     */
    @Override
    public int deleteATicketOrdersByOrderIds(Long[] orderIds)
    {
        return aTicketOrdersMapper.deleteATicketOrdersByOrderIds(orderIds);
    }

    /**
     * 删除门票订单信息
     * 
     * @param orderId 门票订单主键
     * @return 结果
     */
    @Override
    public int deleteATicketOrdersByOrderId(Long orderId)
    {
        return aTicketOrdersMapper.deleteATicketOrdersByOrderId(orderId);
    }
}
