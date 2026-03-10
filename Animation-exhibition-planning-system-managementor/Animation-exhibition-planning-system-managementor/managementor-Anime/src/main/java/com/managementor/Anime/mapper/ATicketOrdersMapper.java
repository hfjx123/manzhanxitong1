package com.managementor.Anime.mapper;

import java.util.List;
import com.managementor.Anime.domain.ATicketOrders;

/**
 * 门票订单Mapper接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface ATicketOrdersMapper 
{
    /**
     * 查询门票订单
     * 
     * @param orderId 门票订单主键
     * @return 门票订单
     */
    public ATicketOrders selectATicketOrdersByOrderId(Long orderId);

    /**
     * 查询门票订单列表
     * 
     * @param aTicketOrders 门票订单
     * @return 门票订单集合
     */
    public List<ATicketOrders> selectATicketOrdersList(ATicketOrders aTicketOrders);

    /**
     * 新增门票订单
     * 
     * @param aTicketOrders 门票订单
     * @return 结果
     */
    public int insertATicketOrders(ATicketOrders aTicketOrders);

    /**
     * 修改门票订单
     * 
     * @param aTicketOrders 门票订单
     * @return 结果
     */
    public int updateATicketOrders(ATicketOrders aTicketOrders);

    /**
     * 删除门票订单
     * 
     * @param orderId 门票订单主键
     * @return 结果
     */
    public int deleteATicketOrdersByOrderId(Long orderId);

    /**
     * 批量删除门票订单
     * 
     * @param orderIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteATicketOrdersByOrderIds(Long[] orderIds);
}
