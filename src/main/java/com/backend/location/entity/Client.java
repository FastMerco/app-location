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

public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long idClient;
    private String nom;
    private  Integer age;
    private String profession;
    private String adresse;
    private int tel;
    private String numeroPermis;
    @OneToMany(mappedBy = "client")
    private  List<Demande> listDemandeClient;
    @OneToMany(mappedBy = "client")
    private List<Facture> listFacture;
}
