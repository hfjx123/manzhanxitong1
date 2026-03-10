package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.TicketOrder;

import java.util.List;

public interface TicketOrderService {
    void createTicketOrder(TicketOrder ticketOrder);
    List<TicketOrder> getOrdersByUserId(Long uId);
    void updateTicketOrder(Long id, TicketOrder ticketOrder);
}