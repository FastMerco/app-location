package com.backend.location.entity;

import com.backend.location.enums.RoleGerant;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Gerant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idGerant;
    private  String nomGerant;
    private  String login;
    private String motPasse;
    @Enumerated(EnumType.STRING)
    private RoleGerant role;

}
