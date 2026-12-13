package com.backend.location.dto.full;

import com.backend.location.dto.basic.ClientBasicDTO;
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

public class ContratFullDTO extends ContratBasicDTO {

    private DemandeBasicDTO demande;
}
