package com.backend.location.controller;

import com.backend.location.dto.basic.VoitureBasicDTO;
import com.backend.location.dto.full.VoitureFullDTO;
import com.backend.location.service.VoitureService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("voitures")
public class VoitureController {

    private final VoitureService voitureService;

    @GetMapping
    public List<VoitureBasicDTO> getAllCar(){
        return voitureService.listerVoitures();
    }

    @GetMapping("{id}")
    public VoitureFullDTO getOneCar(@PathVariable long id){
        return voitureService.rechercherVoiture(id);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteCar(@PathVariable long id){
        String message = voitureService.supprimerVoitures(id);
        return  new  ResponseEntity<>(message,HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<VoitureFullDTO> addOneCar( @Validated  @RequestBody VoitureFullDTO voitures){
        return ResponseEntity.status(HttpStatus.CREATED).body(voitureService.ajouterVoiture(voitures));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VoitureFullDTO> updateCar(@PathVariable Long id, @RequestBody VoitureFullDTO voitureFullDTO){

        return new ResponseEntity<>(voitureService.modifierVoiture(id, voitureFullDTO),HttpStatus.OK);
    }
}
