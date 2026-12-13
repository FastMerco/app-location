package com.backend.location.dto.basic;

import com.backend.location.enums.StatutContrat;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@SuperBuilder
@Getter
@Setter
@NoArgsConstructor

public class ContratBasicDTO {

    private Long idContrat;
    private LocalDate dateReservation;
    private LocalDate finReservation;
    private double caution;
    private  double prixJournalier;
    private BigDecimal prixTotal;
    private StatutContrat statutContrat;
}
