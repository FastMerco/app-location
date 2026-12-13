package com.backend.location.dto.full;

import com.backend.location.dto.basic.ContratBasicDTO;
import com.backend.location.dto.basic.FactureBasicDTO;
import com.backend.location.entity.Client;
import com.backend.location.entity.Contrat;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class FactureFullDTO extends FactureBasicDTO {

    private List<ContratBasicDTO> listContrats;
    private ClientFullDTO client;
}
