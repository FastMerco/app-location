package com.backend.location.dto.basic;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
public class FactureBasicDTO {

    private Long idFacture;
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime dateDelivrance;
    private BigDecimal montantARegler;
    private BigDecimal montantRegle;
    private BigDecimal montantRestant;
}
