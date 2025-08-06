package online.ticket.booking.example.travel.service.imple;





import lombok.RequiredArgsConstructor;
import online.ticket.booking.example.travel.model.User;
import online.ticket.booking.example.travel.model.UserRole;
import online.ticket.booking.example.travel.repository.RoleRepository;
import online.ticket.booking.example.travel.repository.UserRepository;
import online.ticket.booking.example.travel.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RoleRepository roleRepo;

    @Override
    public User createUser(User user) {
        Set<UserRole> roles = new HashSet<>();

        for (UserRole r : user.getRoles()) {
            UserRole found = roleRepo.findByName(r.getName())
                    .orElseThrow(() -> new RuntimeException("Role not found: " + r.getName()));
            roles.add(found);
        }

        user.setRoles(roles);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }



//    public User createUser(User user) {
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        user.setRole("ROLE_USER");
//        return userRepository.save(user);
//    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
