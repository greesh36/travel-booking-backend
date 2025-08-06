package online.ticket.booking.example.travel.controller;

import lombok.RequiredArgsConstructor;
import online.ticket.booking.example.travel.model.Ticket;
import online.ticket.booking.example.travel.model.TicketRequest;
import online.ticket.booking.example.travel.model.User;
import online.ticket.booking.example.travel.service.TicketService;
import online.ticket.booking.example.travel.service.UserService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

        import java.time.LocalDateTime;
import java.util.List;
//
//@RestController
//@RequestMapping("/api/tickets")
//@RequiredArgsConstructor
//public class TicketController {
//
//    private final TicketService ticketService;
//    private final UserService userService;
//
//    @PostMapping("/book")
//    public ResponseEntity<?> bookTicket(
//            @RequestBody TicketRequest request,
//            @AuthenticationPrincipal UserDetails userDetails) {
//
//        String username = userDetails.getUsername();
//        User user = userService.getUserByUsername(username).orElseThrow();
//
//        Ticket ticket = ticketService.bookTicket(user, request.getFrom(), request.getTo(), request.getDate(), request.getAmount());
//        System.out.println("Ticket booked: " + ticket.getId());
//
//        return ResponseEntity.ok(ticket);
//    }
//
//
//    @GetMapping("/{id}")
//    public ResponseEntity<?> getTicket(@PathVariable Long id) {
//        return ticketService.getTicketById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @PostMapping("/{id}/cancel")
//    public ResponseEntity<?> cancelTicket(@PathVariable Long id) {
//        ticketService.cancelTicket(id);
//        return ResponseEntity.ok("Ticket cancelled successfully.");
//    }
//
//    @GetMapping("/my")
//    public ResponseEntity<List<Ticket>> getMyTickets(@AuthenticationPrincipal UserDetails userDetails) {
//        String username = userDetails.getUsername();
//        User user = userService.getUserByUsername(username).orElseThrow();
//        return ResponseEntity.ok(ticketService.getTicketsByUserId(user.getId()));
//    }
//}
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;
    private final UserService userService;

    @PostMapping("/book")
    @PreAuthorize("hasRole('USER')")  // ✅ Only USERs can book
    public ResponseEntity<?> bookTicket(
            @RequestBody TicketRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        String username = userDetails.getUsername();
        User user = userService.getUserByUsername(username).orElseThrow();
        Ticket ticket = ticketService.bookTicket(user, request.getFrom(), request.getTo(), request.getDate(), request.getAmount());
        System.out.println("Ticket booked: " + ticket.getId());
        return ResponseEntity.ok(ticket);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')") // ✅ Both USER & ADMIN can view ticket
    public ResponseEntity<?> getTicket(@PathVariable Long id) {
        return ticketService.getTicketById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/cancel")
    @PreAuthorize("hasRole('USER')") // ✅ Only USER can cancel
    public ResponseEntity<?> cancelTicket(@PathVariable Long id) {
        ticketService.cancelTicket(id);
        return ResponseEntity.ok("Ticket cancelled successfully.");
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')") // ✅ Only USER can view their tickets
    public ResponseEntity<List<Ticket>> getMyTickets(@AuthenticationPrincipal UserDetails userDetails) {
        String username = userDetails.getUsername();
        User user = userService.getUserByUsername(username).orElseThrow();
        return ResponseEntity.ok(ticketService.getTicketsByUserId(user.getId()));
    }
}
