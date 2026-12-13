package com.backend.location.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Facture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFacture;
    private LocalDateTime dateDelivrance;
    private BigDecimal montantARegler;
    private BigDecimal montantRegle;
    private BigDecimal montantRestant;
    @OneToMany(mappedBy = "facture")
    private List<Contrat> listContrats;
    @ManyToOne
    private Client client;

}
