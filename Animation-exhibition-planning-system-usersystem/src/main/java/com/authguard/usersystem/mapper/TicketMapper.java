package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Ticket;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TicketMapper {
    List<Ticket> selectAllTickets();
    int updateTicketQuantity(Long ticketId, String number);
}