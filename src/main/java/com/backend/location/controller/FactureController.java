package com.backend.location.controller;

import com.backend.location.dto.basic.FactureBasicDTO;
import com.backend.location.dto.full.FactureFullDTO;
import com.backend.location.service.FactureService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("factures")

public class FactureController {

    private final FactureService factureService;

    @GetMapping
    public List<FactureBasicDTO> getAllFacture(){
        return factureService.listerFacture();
    }

    @GetMapping("{id}")
    public FactureFullDTO getOneFacture(@PathVariable Long id){

        return factureService.rechercherFacture(id);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteFacture(@PathVariable long id){
        String message = factureService.supprimerFacture(id);
        return  new  ResponseEntity<>(message, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<FactureFullDTO> ajouterUnNouvelleFacture(@Validated @RequestBody FactureFullDTO factureFullDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(factureService.creerFacture(factureFullDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FactureFullDTO> modifierUneFactureExistante(@PathVariable Long id, @RequestBody FactureFullDTO factureFullDTO ){
        return new ResponseEntity<>(factureService.modifierFacture(id, factureFullDTO) ,HttpStatus.OK);
    }
}
