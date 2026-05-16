package service;

import java.util.Optional;
import java.util.UUID;

import domain.Ticket;
import domain.Vehical;
import repository.TicketRepository;

public class TicketService {

    private TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket createTicket(Vehical vehical, UUID slotId) {
        Ticket ticket = new Ticket(vehical.getId(), slotId);
        ticketRepository.save(ticket);
        System.out.println("[SERVICE] Ticket generated successfully: " + ticket.getId());
        return ticket;
    }

    public Optional<Ticket> getTicket(UUID ticketId) {
        System.out.println("[SERVICE] Retrieving ticket: " + ticketId);
        return ticketRepository.findById(ticketId);
    }

    public void deactivateTicket(UUID ticketId) {
        System.out.println("[SERVICE] Deactivating ticket: " + ticketId);
        ticketRepository.deactivateTicket(ticketId);
    }

}
