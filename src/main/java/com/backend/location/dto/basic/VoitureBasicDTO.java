package com.backend.location.dto.basic;

import lombok.*;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
@Setter
@NoArgsConstructor

public class VoitureBasicDTO {

     private Long idVoiture;
     private String matricule;
     private String marque;
     private String modele;
     private String couleur;

}
