package com.backend.location.repository;

import com.backend.location.entity.Facture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FactureRepository extends JpaRepository< Facture , Long> {
}
