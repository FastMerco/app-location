package com.backend.location.entity;

import com.backend.location.enums.StatutContrat;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@SuperBuilder
@NoArgsConstructor
@Getter
@Setter
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrat;
    private LocalDate dateReservation;
    private LocalDate finReservation;
    private double caution;
    private  double prixJournalier;
    private BigDecimal prixTotal;
    @Enumerated(EnumType.STRING)
    private StatutContrat statutContrat;
    @OneToOne
    private Demande demande;
    @ManyToOne
    private Facture facture;


}
