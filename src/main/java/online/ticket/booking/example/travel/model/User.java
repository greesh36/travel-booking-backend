//package online.ticket.booking.example.travel.model;
//
//
//
//import com.fasterxml.jackson.annotation.JsonManagedReference;
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.util.HashSet;
//import java.util.Set;
//
//    @Entity
//    @Data
//    @NoArgsConstructor
//    @AllArgsConstructor
//    @Builder
//    public class User {
//
//        @Id
//        @GeneratedValue(strategy = GenerationType.IDENTITY)
//        private Long id;
//
//        private String username;
//        private String email;
//        private String password;
//
//        // ROLE_USER, ROLE_ADMIN
//        private String role;
//
//        @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
//        @JsonManagedReference  // 🔥 ADD THIS
//        private Set<Ticket> tickets = new HashSet<>();
//
//        @ManyToMany(fetch = FetchType.EAGER)
//        @JoinTable(name = "user_roles",
//                joinColumns = @JoinColumn(name = "user_id"),
//                inverseJoinColumns = @JoinColumn(name = "role_id"))
//        private Set<Role> roles = new HashSet<>();
//
//    }
//
//
package online.ticket.booking.example.travel.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;


import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;
    private String password;

    // 🔥 REMOVE this old role field, you now use Set<Role> below!
    // private String role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonManagedReference
    private Set<Ticket> tickets = new HashSet<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<UserRole> roles = new HashSet<>();

}
