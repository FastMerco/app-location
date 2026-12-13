package com.backend.location.service;

import com.backend.location.dto.basic.ContratBasicDTO;
import com.backend.location.dto.basic.FactureBasicDTO;
import com.backend.location.dto.full.FactureFullDTO;
import com.backend.location.entity.Contrat;
import com.backend.location.entity.Facture;
import com.backend.location.enums.StatutContrat;
import com.backend.location.repository.ContratRepository;
import com.backend.location.repository.FactureRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
@Getter
@Setter
public class FactureService {

    private final FactureRepository factureRepository;
    private final ModelMapper modelMapper;
    private final List<Contrat>  contrats;
    private final ContratRepository contratRepository;

    public FactureFullDTO creerFacture(FactureFullDTO factureFullDTO){

        List<Contrat> contratList = new ArrayList<>();
        for(ContratBasicDTO c : factureFullDTO.getListContrats()){
             Contrat contrat = contratRepository.findById(c.getIdContrat()).orElseThrow(()-> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                     "Contrat  introuvable"));
             contrats.add(contrat);
        }
        contratList =contrats
                .stream()
                .filter(contrat -> contrat.getStatutContrat() != StatutContrat.ANNULE)
                .filter(contrat -> contrat.getDemande().getClient().getNom().equalsIgnoreCase(factureFullDTO.getClient().getNom()))
                .toList();
        if (contratList.isEmpty()){
            throw  new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Aucun contrat validé pour ce client");
        }

        Facture facture = modelMapper.map(factureFullDTO, Facture.class);
        facture.setClient(contratList.get(0).getDemande().getClient());
        contratList.forEach(contrat -> contrat.setFacture(facture));
        facture.setListContrats(contratList);
        BigDecimal montant = contratList.stream().map(Contrat::getPrixTotal)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        facture.setMontantARegler(montant);
        BigDecimal paye = facture.getMontantRegle();
        if(paye == null || paye.signum() <0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Le montant payé est invalide");
        }
        if(paye.compareTo(montant)>0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Le montant payé dépasse le montant à payer");
        }

        facture.setMontantRestant(montant.subtract(paye));

        Facture factureSaved =factureRepository.save(facture);
        FactureFullDTO factureSavedReturned = modelMapper.map(factureSaved, FactureFullDTO.class);

        return  factureSavedReturned;
    }

    public FactureFullDTO modifierFacture( Long idFacture, FactureFullDTO factureFullDTO) {

    Facture factureExistante = factureRepository.findById(idFacture).orElse(null);

    if (factureExistante != null){
        modelMapper.map(factureFullDTO, factureExistante);
        Facture factureSaved = factureRepository.save(factureExistante);
        FactureFullDTO factureSavedRetuned = modelMapper.map(factureSaved, FactureFullDTO.class);

        return factureSavedRetuned;
    }else {
        return  null;
    }
    }

    public String supprimerFacture(Long idFacture){

        if (factureRepository.existsById(idFacture)){
            factureRepository.deleteById(idFacture);
            return "Suppression reussite";

        }else {

            return "Facture inexistante";
        }
    }

    public FactureFullDTO rechercherFacture(Long idFacture){

        return factureRepository.findById(idFacture)
                .map(facture -> modelMapper.map(facture, FactureFullDTO.class))
                .orElse(null);
    }

    public List <FactureBasicDTO> listerFacture(){

        return factureRepository.findAll()
                .stream()
                .map(facture -> modelMapper.map(facture, FactureBasicDTO.class))
                .toList();
    }
}
