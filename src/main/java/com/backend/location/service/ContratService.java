package com.backend.location.service;

import com.backend.location.dto.basic.ContratBasicDTO;
import com.backend.location.dto.full.ContratFullDTO;
import com.backend.location.entity.Contrat;
import com.backend.location.entity.Demande;
import com.backend.location.enums.StatutDemande;
import com.backend.location.repository.ContratRepository;
import com.backend.location.repository.DemandeRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@AllArgsConstructor

public class ContratService {

    private final ContratRepository contratRepository;
    private  final ModelMapper modelMapper;
    private final DemandeRepository demandeRepository;


public ContratFullDTO creerContrat(ContratFullDTO contratFullDTO) {

    Demande demande = demandeRepository.findById(contratFullDTO.getDemande().getIdDemande()).orElse(null);

    if (demande.getClient().getAge() <= 25) {

        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"L'age du client n'est pas conforme");
    }
    if(demande.getClient().getProfession() == null || demande.getClient().getProfession().isBlank()){
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"La profession doit etre obligatoirement rempli");
    }
    if (contratRepository.existeChevauchement(demande.getVoiture().getIdVoiture(), contratFullDTO.getDateReservation(),contratFullDTO.getFinReservation())) {

            throw new ResponseStatusException(HttpStatus.CONFLICT,"Voiture en service sur cette periode ");
    }
    if (demande.getStatut() == StatutDemande.EN_COURS) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"La demande est encore en cours de traitement");
    }
    if (demande.getStatut() == StatutDemande.REJETEE) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"La demande a été rejetéé");
    }

    Demande demandeObtenue = demandeRepository.findById(contratFullDTO.getDemande().getIdDemande()).orElse(null);

    Contrat contratToSave = modelMapper.map(contratFullDTO, Contrat.class);
    contratToSave.setDemande(demandeObtenue);
    contratToSave.setPrixTotal(calculPrixTotal(contratToSave.getDateReservation(),contratToSave.getFinReservation(),contratToSave.getCaution(),contratToSave.getPrixJournalier()));
    Contrat contratSaved = contratRepository.save(contratToSave);
    ContratFullDTO contratReturned = modelMapper.map(contratSaved, ContratFullDTO.class);
    return contratReturned;
}

public String supprimerContrat(Long idContrat){
    if (contratRepository.existsById(idContrat)){
        contratRepository.deleteById(idContrat);
        return "Suppression reussite";
    }else {
        return "Contrat inexistant";
    }
}

public ContratFullDTO modifierContrat(Long idContrat, ContratFullDTO contratFullDTO){

    Contrat contratExistant= contratRepository.findById(idContrat).orElse(null);

    if(contratExistant != null){

        modelMapper.map(contratFullDTO, contratExistant);
        Contrat contratUpdatedSaved= contratRepository.save(contratExistant);
        ContratFullDTO contratUpdateReturned = modelMapper.map(contratUpdatedSaved, ContratFullDTO.class);
        return contratUpdateReturned;

    }else{
        return null;
    }
}

public ContratFullDTO rechercherContrat(Long idContrat){
    return  contratRepository.findById(idContrat)
            .map(contratLocation -> modelMapper.map(contratLocation,ContratFullDTO.class))
            .orElse(null);
}

public List<ContratBasicDTO> listerContrat(){
    return contratRepository.findAll()
            .stream()
            .map(contratLocation -> modelMapper.map(contratLocation,ContratBasicDTO.class))
            .toList();
}

public BigDecimal calculPrixTotal(LocalDate dateReservation, LocalDate finReservation, double prixJournalier, double caution){
    long jours= ChronoUnit.DAYS.between(dateReservation, finReservation);
    if(jours <= 0){
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"La date de fin doit etre après la date de debut");
    }
    double total= caution + (prixJournalier*jours);
    BigDecimal prixFinal = modelMapper.map(total, BigDecimal.class);
    return prixFinal;
}
}
