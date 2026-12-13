package com.backend.location.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Voiture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVoiture;
    private String matricule;
    private String marque;
    private String modele;
    private String couleur;
    @OneToMany(mappedBy = "voiture")
    private List<Demande> demandeList;
}
