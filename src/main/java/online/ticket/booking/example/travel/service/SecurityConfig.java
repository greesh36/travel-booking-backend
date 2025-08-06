package online.ticket.booking.example.travel.service;


import lombok.RequiredArgsConstructor;
import online.ticket.booking.example.travel.model.ERole;
import online.ticket.booking.example.travel.model.User;
import online.ticket.booking.example.travel.model.UserRole;
import online.ticket.booking.example.travel.repository.RoleRepository;
import online.ticket.booking.example.travel.repository.UserRepository;
import online.ticket.booking.example.travel.security.jwt.AuthEntryPointJwt;
import online.ticket.booking.example.travel.security.jwt.AuthTokenFilter;
import online.ticket.booking.example.travel.service.imple.UserDetailsServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.*;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    private final UserDetailsServiceImpl userDetailsService;
    private final AuthEntryPointJwt unauthorizedHandler;
    private final AuthTokenFilter authTokenFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**", "/api/users/register").permitAll()
                        .anyRequest().authenticated()
                );

        http.addFilterBefore(authTokenFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }



    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
            throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CommandLineRunner initUsers(UserRepository userRepo, RoleRepository roleRepo, PasswordEncoder encoder) {
        return args -> {
            if (userRepo.findByUsername("admin").isEmpty()) {
                UserRole adminRole = roleRepo.findByName(ERole.ROLE_ADMIN)
                        .orElseGet(() -> roleRepo.save(new UserRole(null, ERole.ROLE_ADMIN)));



                User admin = User.builder()
                        .username("admin")
                        .email("admin@example.com")
                        .password(encoder.encode("admin123"))
                        .roles(Set.of(adminRole))
                        .build();

                userRepo.save(admin);
                System.out.println("✅ Admin created: admin/admin123");
            }
        };
    }

}

