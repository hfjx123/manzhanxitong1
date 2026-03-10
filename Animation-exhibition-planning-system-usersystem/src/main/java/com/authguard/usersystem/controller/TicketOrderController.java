package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.TicketOrder;
import com.authguard.usersystem.service.TicketOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-orders")
public class TicketOrderController {

    @Autowired
    private TicketOrderService ticketOrderService;

    @PostMapping
    public void createTicketOrder(@RequestBody TicketOrder ticketOrder) {
        ticketOrderService.createTicketOrder(ticketOrder);
    }

    @GetMapping("/user/{uId}")
    public List<TicketOrder> getOrdersByUserId(@PathVariable Long uId) {
        return ticketOrderService.getOrdersByUserId(uId);
    }

    @PutMapping("/{id}")
    public void updateTicketOrder(@PathVariable Long id, @RequestBody TicketOrder ticketOrder) {
        ticketOrderService.updateTicketOrder(id, ticketOrder);
    }
}