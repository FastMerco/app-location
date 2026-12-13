package com.backend.location.entity;

import com.backend.location.enums.StatutDemande;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Demande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDemande;
    @Enumerated(EnumType.STRING)
    private StatutDemande statut;
    @ManyToOne
    private Voiture voiture;
    @ManyToOne
    private Client client;
    @OneToOne(optional = true)
    private Contrat contrat;
}
