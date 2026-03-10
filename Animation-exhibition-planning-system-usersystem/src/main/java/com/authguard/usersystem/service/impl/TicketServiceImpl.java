package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Ticket;
import com.authguard.usersystem.mapper.TicketMapper;
import com.authguard.usersystem.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {

    @Autowired
    private TicketMapper ticketMapper;

    @Override
    public List<Ticket> getAllTickets() {
        return ticketMapper.selectAllTickets();
    }

    @Override
    public void updateTicketQuantity(Long id, String number) {
        ticketMapper.updateTicketQuantity(id, number);
    }
}