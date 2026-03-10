package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.TicketOrder;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TicketOrderMapper {
    int insertTicketOrder(TicketOrder ticketOrder);
    List<TicketOrder> selectOrdersByUserId(Long uId);
    int updateTicketOrder(TicketOrder ticketOrder);
}