package com.backend.location.repository;

import com.backend.location.entity.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface VoitureRepository extends JpaRepository<Voiture, Long> {


}
