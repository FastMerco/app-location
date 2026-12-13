package com.backend.location.repository;

import com.backend.location.dto.full.ClientFullDTO;
import com.backend.location.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByNom(String nom);
}
