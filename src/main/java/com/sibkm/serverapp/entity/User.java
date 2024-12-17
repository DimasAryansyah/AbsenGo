package com.sibkm.serverapp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_user;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    private String email;

    // Many-to-One dengan Role
    @ManyToOne
    @JoinColumn(name = "id_role", referencedColumnName = "id_role")
    private Role role;

    // One-to-One dengan DetailUser
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private DetailUser detailUser;

    // One-to-Many dengan Agenda
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Agenda> agendas;

    // Many-to-Many dengan Absensi melalui DetailAbsensi
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private Set<DetailAbsensi> detailAbsensis;
}
