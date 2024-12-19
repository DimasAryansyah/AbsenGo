package com.sibkm.serverapp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_role", referencedColumnName = "id_role")
    @JsonIgnore
    private Role role;

    // One-to-One dengan DetailUser
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private DetailUser detailUser;

    // One-to-Many dengan Agenda
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Agenda> agendas;

    // Many-to-Many dengan Absensi melalui DetailAbsensi
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<DetailAbsensi> detailAbsensis;

    // One-to-One dengan DetailMbkm
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private DetailMbkm detailMbkm;

    // One-to-One dengan Bidang
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Bidang bidang;

    // Getter untuk email
    public String getEmail() {
        return this.email;
    }

    // Setter untuk email
    public void setEmail(String email) {
        this.email = email;
    }
}
