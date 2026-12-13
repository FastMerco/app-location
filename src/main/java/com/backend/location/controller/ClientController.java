package com.backend.location.controller;

import com.backend.location.dto.basic.ClientBasicDTO;
import com.backend.location.dto.full.ClientFullDTO;
import com.backend.location.service.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clients")
@AllArgsConstructor
public class ClientController {
    private final ClientService clientService;

    @GetMapping
    public List<ClientBasicDTO> getAllClient(){
        return clientService.listerclient();
    }

    @GetMapping("{id}")
    public ClientFullDTO getOneClient(@PathVariable Long id){
        return clientService.rechercherClient(id);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteClient(@PathVariable long id){
        String message = clientService.supprimerClient(id);
        return  new  ResponseEntity<>(message, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ClientFullDTO> ajouterUnNouveauClient(@Validated @RequestBody ClientFullDTO clientFullDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.ajouterClient(clientFullDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientFullDTO> modifierUnClientExistant(@PathVariable Long id, @RequestBody ClientFullDTO clientFullDTOModifierSaisiDansPostman ){
        return new ResponseEntity<>(clientService.modifierClient(id,clientFullDTOModifierSaisiDansPostman) ,HttpStatus.OK);
    }
}

