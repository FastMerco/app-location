package com.backend.location.service;


import com.backend.location.dto.basic.DemandeBasicDTO;
import com.backend.location.dto.full.DemandeFullDTO;
import com.backend.location.entity.Client;
import com.backend.location.entity.Contrat;
import com.backend.location.entity.Demande;
import com.backend.location.entity.Voiture;
import com.backend.location.repository.ClientRepository;
import com.backend.location.repository.ContratRepository;
import com.backend.location.repository.DemandeRepository;
import com.backend.location.repository.VoitureRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DemandeService {

    private  final DemandeRepository demandeRepository;
    private final ModelMapper modelMapper;
    private  final ClientRepository clientRepository;
    private final VoitureRepository voitureRepository;
    private final ContratRepository contratRepository;

    public DemandeFullDTO enregistrerDemande( DemandeFullDTO demandeFullDTO){

        Client client= clientRepository.findByNom(demandeFullDTO.getClient().getNom()).orElse(null);
        if(client == null){
            client = modelMapper.map(demandeFullDTO.getClient(), Client.class);
            client= clientRepository.save(client);
        }
        Voiture voiture= voitureRepository.findById(demandeFullDTO.getVoiture().getIdVoiture()).orElse(null);
        Contrat contrat = contratRepository.findById(demandeFullDTO.getContrat().getIdContrat()).orElse(null);
        Demande demandeToSave= modelMapper.map(demandeFullDTO, Demande.class);
        demandeToSave.setClient(client);
        demandeToSave.setVoiture(voiture);
        demandeToSave.setContrat(contrat);
        Demande demandeSaved = demandeRepository.save(demandeToSave);
        DemandeFullDTO demandeReturned = modelMapper.map(demandeSaved, DemandeFullDTO.class);

        return demandeReturned;

    }

    public String supprimerDemande(Long idDemande){

        if (demandeRepository.existsById(idDemande)){
            demandeRepository.deleteById(idDemande);
            return "Suppression reussite";

        }else {

            return "Demande inexistante";
        }
    }

    public DemandeFullDTO modifierDemande(Long idDemande, DemandeFullDTO demandeFullDTO){

        Demande demandeExistante = demandeRepository.findById(idDemande).orElse(null);

        if (demandeExistante!=null){

            modelMapper.map(demandeFullDTO, demandeExistante);
            Demande demandeUpdateSaved = demandeRepository.save(demandeExistante);
            DemandeFullDTO demandeUpdateReturned = modelMapper.map(demandeUpdateSaved,DemandeFullDTO.class);

            return demandeUpdateReturned;
        }else{

            return null;
        }
    }

    public DemandeFullDTO rechercherDemande( Long idDemande){

        return demandeRepository.findById(idDemande)
                .map(demande -> modelMapper.map(demande, DemandeFullDTO.class))
                .orElse(null);
    }

    public List <DemandeBasicDTO> listerDemande(){

        return demandeRepository.findAll()
                .stream()
                .map(demande -> modelMapper.map(demande, DemandeBasicDTO.class))
                .toList();
    }
}
