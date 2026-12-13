package com.backend.location.repository;

import com.backend.location.entity.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository

public interface ContratRepository extends JpaRepository<Contrat, Long> {

    @Query("""
SELECT COUNT(c) >0 FROM Contrat c 
WHERE c.demande.voiture.id = :idVoiture
  AND c.dateReservation < :finReservation
  AND c.finReservation > :dateReservation
""")
    boolean existeChevauchement(Long idVoiture, LocalDate dateReservation, LocalDate finReservation);
}
