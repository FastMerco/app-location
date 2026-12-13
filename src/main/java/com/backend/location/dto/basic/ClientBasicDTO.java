package com.backend.location.dto.basic;

import lombok.*;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@NoArgsConstructor
@Getter
@Setter

public class ClientBasicDTO {

    private Long idClient;
    private String nom;
    private  Integer age;
    private String profession;
    private String adresse;
    private Integer tel;
    private String numeroPermis;

}
