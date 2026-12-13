package com.backend.location.controller;

import com.backend.location.dto.basic.GerantBasicDTO;
import com.backend.location.dto.full.GerantFullDTO;
import com.backend.location.service.GerantService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("gerants")
@AllArgsConstructor
public class GerantController {

    private final GerantService gerantService;

    @GetMapping
    public List<GerantBasicDTO> getAllGerant(){

        return gerantService.listerGerant();
    }

    @GetMapping("{id}")
    public GerantFullDTO getOneGerant(@PathVariable Long id){

        return gerantService.rechercherGerant(id);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteGerant(@PathVariable Long id){

        String message = gerantService.supprimerGerant(id);

        return  new ResponseEntity<>(message, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<GerantFullDTO> addGerant( @RequestBody GerantFullDTO gerantFullDTO){

        return ResponseEntity.status(HttpStatus.CREATED).body(gerantService.enregistrerGerant(gerantFullDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GerantFullDTO> updateGerant(@PathVariable Long id,@RequestBody GerantFullDTO gerantFullDTO ){

        return new ResponseEntity<>(gerantService.modifierGerant(id, gerantFullDTO), HttpStatus.OK);
    }
}
