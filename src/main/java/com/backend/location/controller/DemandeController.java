package com.backend.location.controller;


import com.backend.location.dto.basic.DemandeBasicDTO;
import com.backend.location.dto.full.DemandeFullDTO;
import com.backend.location.service.DemandeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("demandes")
@AllArgsConstructor
public class DemandeController {

    private final DemandeService demandeService;

    @GetMapping
    public List<DemandeBasicDTO> getAllDemande(){

        return demandeService.listerDemande();
    }

    @GetMapping("{id}")
    public DemandeFullDTO getOneDemande( @PathVariable Long id){

        return demandeService.rechercherDemande(id);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteDemande(@PathVariable Long id){

        String message = demandeService.supprimerDemande(id);
        return  new ResponseEntity<>(message, HttpStatus.OK);
    }

    @PostMapping
    public  ResponseEntity<DemandeFullDTO> addOneDemande( @RequestBody DemandeFullDTO demandeFullDTO){

        return ResponseEntity.status(HttpStatus.CREATED).body(demandeService.enregistrerDemande(demandeFullDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DemandeFullDTO> updateDemande( @PathVariable Long id, @RequestBody DemandeFullDTO demandeFullDTO){

        return  new ResponseEntity<>(demandeService.modifierDemande(id, demandeFullDTO),HttpStatus.OK);
    }
}
