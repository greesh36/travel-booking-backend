package online.ticket.booking.example.travel.repository;


import online.ticket.booking.example.travel.model.ERole;
import online.ticket.booking.example.travel.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.management.relation.Role;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<UserRole, Long> {
    Optional<UserRole> findByName(ERole name);
}


