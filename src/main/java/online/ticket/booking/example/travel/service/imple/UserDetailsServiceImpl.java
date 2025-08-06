package online.ticket.booking.example.travel.service.imple;




import lombok.RequiredArgsConstructor;


import online.ticket.booking.example.travel.model.User;
import online.ticket.booking.example.travel.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepo;

//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        User user = userRepo.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//
//        return org.springframework.security.core.userdetails.User
//                .withUsername(user.getUsername())
//                .password(user.getPassword())
//                .roles(user.getRoles().replace("ROLE_", ""))
//                .build();
//    }
@Override
public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User user = userRepo.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    // 👇 Convert Set<Role> to String[] of role names
    String[] roles = user.getRoles()
            .stream()
            .map(role -> role.getName().name().replace("ROLE_", ""))  // ERole enum to String
            .toArray(String[]::new);

    return org.springframework.security.core.userdetails.User
            .withUsername(user.getUsername())
            .password(user.getPassword())
            .roles(roles) // 🚀 Inject array of roles here
            .build();
}

}
