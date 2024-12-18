package com.sibkm.serverapp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "role")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_role;

    private String role;

    // Many-to-Many dengan Priviledge
    @ManyToMany
    @JoinTable(name = "role_priviledge", joinColumns = @JoinColumn(name = "id_role"), inverseJoinColumns = @JoinColumn(name = "id_priviledge"))
    private Set<Priviledge> priviledges;
}
