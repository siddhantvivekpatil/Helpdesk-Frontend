package com.substring.helpdesk.service;

import com.substring.helpdesk.entity.Ticket;
import com.substring.helpdesk.repository.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
@Getter
@Setter
@RequiredArgsConstructor
public class TicketService {
    public final TicketRepository ticketRepository;

    @Transactional
    public Ticket createTicket(Ticket ticket){
        ticket.setId(null);
        return ticketRepository.save(ticket);
    }

    @Transactional
    public Ticket updateTicket(Ticket ticket){
        return ticketRepository.save(ticket);
    }


    public Ticket getTicket(Long ticketId){
        return ticketRepository.findById(ticketId).orElse(null);
    }

    public Ticket getTicketByEmailId(String username){
        return ticketRepository.findByEmail(username).orElse(null);
    }
}
