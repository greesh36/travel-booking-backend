package online.ticket.booking.example.travel.service.imple;




import lombok.RequiredArgsConstructor;
import online.ticket.booking.example.travel.model.Ticket;
import online.ticket.booking.example.travel.model.User;
import online.ticket.booking.example.travel.repository.TicketRepository;
import online.ticket.booking.example.travel.service.TicketService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    @Override
    public Ticket bookTicket(User user, String from, String to, LocalDateTime date, double amount) {
        Ticket ticket = Ticket.builder()
                .user(user)
                .fromLocation(from)
                .toLocation(to)
                .travelDate(date)
                .amount(amount)
                .isCancelled(false)
                .build();
        return ticketRepository.save(ticket);
    }

    @Override
    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    @Override
    public void cancelTicket(Long id) {
        ticketRepository.findById(id).ifPresent(ticket -> {
            ticket.setCancelled(true);
            ticketRepository.save(ticket);
        });
    }

    @Override
    public List<Ticket> getTicketsByUserId(Long userId) {
        return ticketRepository.findByUserId(userId);
    }
}
