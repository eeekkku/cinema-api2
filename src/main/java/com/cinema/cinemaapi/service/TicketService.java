package com.cinema.cinemaapi.service;

import model.Ticket;
import org.springframework.stereotype.Service;
import com.cinema.cinemaapi.repository.TicketRepository;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket sellTicket(Ticket ticket) {
        ticket.validate();
        if (ticketRepository.isSeatTaken(ticket.getSessionId(), ticket.getSeatNumber())) {
            throw new IllegalArgumentException("Seat already taken");
        }
        return ticketRepository.save(ticket);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
}
