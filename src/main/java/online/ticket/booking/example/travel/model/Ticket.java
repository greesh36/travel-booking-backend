package online.ticket.booking.example.travel.model;




import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class Ticket {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String fromLocation;
        private String toLocation;
        private LocalDateTime travelDate;
        private double amount;
        private boolean isCancelled = false;

        @ManyToOne
        @JoinColumn(name = "user_id")
        @JsonBackReference  // 🔥 ADD THIS
        private User user;

    }


