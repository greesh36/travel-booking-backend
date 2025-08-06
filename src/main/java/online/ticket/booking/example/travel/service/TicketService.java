package online.ticket.booking.example.travel.service;




import online.ticket.booking.example.travel.model.Ticket;
import online.ticket.booking.example.travel.model.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TicketService {
    Ticket bookTicket(User user, String from, String to, LocalDateTime date, double amount);
    Optional<Ticket> getTicketById(Long id);
    void cancelTicket(Long id);
    List<Ticket> getTicketsByUserId(Long userId);
}
