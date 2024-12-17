package com.sibkm.serverapp.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "priviledge")
public class Priviledge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_priviledge;

    private String priviledge;
}
