package com.backend.location.dto.full;

import com.backend.location.dto.basic.ClientBasicDTO;
import com.backend.location.dto.basic.ContratBasicDTO;
import com.backend.location.dto.basic.DemandeBasicDTO;
import com.backend.location.dto.basic.FactureBasicDTO;
import com.backend.location.entity.Demande;
import com.backend.location.entity.Facture;
import jakarta.persistence.OneToMany;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@SuperBuilder
@Getter
@Setter
@NoArgsConstructor

public class ClientFullDTO extends ClientBasicDTO {

    private  List<DemandeBasicDTO> listDemandeClient;
    private List<FactureBasicDTO> listFacture;

}
