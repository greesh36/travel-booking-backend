package online.ticket.booking.example.travel.service;




import online.ticket.booking.example.travel.model.User;

import java.util.Optional;

public interface UserService {
    User createUser(User user);
    Optional<User> getUserById(Long id);
    void deleteUser(Long id);
    Optional<User> getUserByUsername(String username);
}