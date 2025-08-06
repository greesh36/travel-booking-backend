package online.ticket.booking.example.travel.model;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TicketRequest {
    private String from;
    private String to;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") // Make sure it matches Postman format
    private LocalDateTime date;

    private double amount;
}
