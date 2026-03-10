package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.TicketOrder;
import com.authguard.usersystem.mapper.TicketOrderMapper;
import com.authguard.usersystem.service.ManagementApiService;
import com.authguard.usersystem.service.TicketOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketOrderServiceImpl implements TicketOrderService {

    @Autowired
    private TicketOrderMapper ticketOrderMapper;

    @Autowired
    private ManagementApiService managementApiService;

    @Override
    public void createTicketOrder(TicketOrder ticketOrder) {
        ticketOrderMapper.insertTicketOrder(ticketOrder);
        // 触发管理端WebSocket推送
        managementApiService.triggerTicketOrderPush();
    }

    @Override
    public List<TicketOrder> getOrdersByUserId(Long uId) {
        return ticketOrderMapper.selectOrdersByUserId(uId);
    }

    @Override
    public void updateTicketOrder(Long id, TicketOrder ticketOrder) {
        ticketOrder.setOrderId(id);
        ticketOrderMapper.updateTicketOrder(ticketOrder);
    }
}