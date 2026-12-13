package com.backend.location.dto.full;

import com.backend.location.dto.basic.ContratBasicDTO;
import com.backend.location.dto.basic.DemandeBasicDTO;
import com.backend.location.dto.basic.VoitureBasicDTO;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@SuperBuilder
@NoArgsConstructor
@Getter
@Setter

public class VoitureFullDTO extends VoitureBasicDTO {

    private List <ContratBasicDTO> contratLocationList;
    private List<DemandeBasicDTO> demandeList;

}
