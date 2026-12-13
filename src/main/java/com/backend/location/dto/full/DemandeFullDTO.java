package com.backend.location.dto.full;

import com.backend.location.dto.basic.ClientBasicDTO;
import com.backend.location.dto.basic.ContratBasicDTO;
import com.backend.location.dto.basic.DemandeBasicDTO;
import com.backend.location.dto.basic.VoitureBasicDTO;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class DemandeFullDTO extends DemandeBasicDTO {

    private ClientBasicDTO client ;
    private VoitureBasicDTO voiture;
    private ContratBasicDTO contrat;
}
