package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Ticket;

import java.util.List;

public interface TicketService {
    List<Ticket> getAllTickets();
    void updateTicketQuantity(Long id, String number);
}