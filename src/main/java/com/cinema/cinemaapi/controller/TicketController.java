package com.cinema.cinemaapi.controller;

import model.Ticket;
import org.springframework.web.bind.annotation.*;
import com.cinema.cinemaapi.service.TicketService;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public Ticket sellTicket(@RequestBody Ticket ticket) {
        return ticketService.sellTicket(ticket);
    }

    @GetMapping
    public List<Ticket> listTickets() {
        return ticketService.getAllTickets();
    }
}
