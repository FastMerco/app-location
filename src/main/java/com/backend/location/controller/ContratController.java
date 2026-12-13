package com.backend.location.controller;

import com.backend.location.dto.basic.ContratBasicDTO;
import com.backend.location.dto.full.ContratFullDTO;
import com.backend.location.service.ContratService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("contrats")
@AllArgsConstructor
public class ContratController {

    private final ContratService contratService;

    @GetMapping
    public List<ContratBasicDTO> getAllContrat() {
        return contratService.listerContrat();
    }

    @GetMapping("{id}")
    public ContratFullDTO getOneContrat(@PathVariable long id) {
        return contratService.rechercherContrat(id);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteCar(@PathVariable long id) {
        String message = contratService.supprimerContrat(id);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<ContratFullDTO> addOneCar(@Validated @RequestBody ContratFullDTO contratFullDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contratService.creerContrat(contratFullDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContratFullDTO> updateContrat(@PathVariable Long id, @RequestBody ContratFullDTO location) {
        return new ResponseEntity<>(contratService.modifierContrat(id, location), HttpStatus.OK);
    }


}

