package com.backend.location.service;

import com.backend.location.dto.basic.GerantBasicDTO;
import com.backend.location.dto.full.GerantFullDTO;
import com.backend.location.entity.Gerant;
import com.backend.location.repository.GerantRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GerantService {

    private final GerantRepository gerantRepository;
    private final ModelMapper modelMapper;

    public GerantFullDTO enregistrerGerant(GerantFullDTO gerantFullDTO){

        Gerant gerantToSave= modelMapper.map(gerantFullDTO, Gerant.class);
        Gerant gerantSaved = gerantRepository.save(gerantToSave);
        GerantFullDTO gerantSavedReturned = modelMapper.map(gerantSaved, GerantFullDTO.class);

        return gerantSavedReturned;

    }

    public String supprimerGerant( Long idGerant){

        if (gerantRepository.existsById(idGerant)){
            gerantRepository.deleteById(idGerant);

            return "Suppression reussite";

        }else{

            return "Gerant inexistant";
        }
    }

    public GerantFullDTO rechercherGerant(Long idGerant){

        return gerantRepository.findById(idGerant)
                .map(gerant -> modelMapper.map(gerant, GerantFullDTO.class))
                .orElse(null);

    }

    public List<GerantBasicDTO> listerGerant(){

        return gerantRepository.findAll()
                .stream()
                .map(gerant -> modelMapper.map(gerant, GerantBasicDTO.class))
                .toList();
    }

    public GerantFullDTO modifierGerant(Long idGerant, GerantFullDTO gerantFullDTO){

        Gerant gerantExistant = gerantRepository.findById(idGerant).orElse(null);

        if (gerantExistant != null){

            modelMapper.map(gerantFullDTO, gerantExistant);
            Gerant gerantUpdatedSaved = gerantRepository.save(gerantExistant);
            gerantUpdatedSaved.setIdGerant(idGerant);
            GerantFullDTO gerantUpdatedReturned = modelMapper.map(gerantUpdatedSaved, GerantFullDTO.class);

            return gerantUpdatedReturned;

        }else{
            return null;
        }
    }

}
