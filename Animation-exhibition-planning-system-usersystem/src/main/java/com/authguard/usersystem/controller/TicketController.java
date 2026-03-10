package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.Ticket;
import com.authguard.usersystem.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @GetMapping
    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @PutMapping("/{id}/quantity")
    public void updateTicketQuantity(@PathVariable Long id, @RequestParam String number) {
        ticketService.updateTicketQuantity(id, number);
    }
}