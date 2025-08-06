package online.ticket.booking.example.travel.payload.request;






import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
