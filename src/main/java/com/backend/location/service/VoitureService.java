package com.backend.location.service;


import com.backend.location.dto.basic.VoitureBasicDTO;
import com.backend.location.dto.full.VoitureFullDTO;
import com.backend.location.entity.Voiture;
import com.backend.location.repository.VoitureRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class VoitureService {

    private  final VoitureRepository voitureRepository;
    private final ModelMapper modelMapper;

    public VoitureFullDTO ajouterVoiture(VoitureFullDTO voitureFullDTO){

        Voiture voitureToSave= modelMapper.map(voitureFullDTO, Voiture.class);
        Voiture voitureSaved = voitureRepository.save(voitureToSave);
        VoitureFullDTO voitureSavedReturned = modelMapper.map(voitureSaved, VoitureFullDTO.class);

        return voitureSavedReturned;

    }

    public VoitureFullDTO rechercherVoiture(Long idVoiture){
        return  voitureRepository.findById(idVoiture)
                .map(voitures -> modelMapper.map(voitures,VoitureFullDTO.class) )
                .orElse(null);
    }

    public List<VoitureBasicDTO> listerVoitures(){
        return voitureRepository.findAll()
                .stream().map(voitures -> modelMapper.map(voitures, VoitureBasicDTO.class))
                .toList();
    }

    public String supprimerVoitures(Long idVoiture){
        if(voitureRepository.existsById(idVoiture)){
            voitureRepository.deleteById(idVoiture);
            return "Suppression avec succès";
        }else {
            return "Voiture inexistante";
        }
    }

    public VoitureFullDTO modifierVoiture(Long idVoiture, VoitureFullDTO voitureFullDTO){

        Voiture voitureExistante = voitureRepository.findById(idVoiture).orElse(null);

        if (voitureExistante != null){

            modelMapper.map(voitureFullDTO,voitureExistante);
            Voiture voitureUpdatedSaved = voitureRepository.save(voitureExistante);
            VoitureFullDTO voitureUpdateReturned = modelMapper.map(voitureUpdatedSaved, VoitureFullDTO.class);
            return voitureUpdateReturned;
        }else {
            return null;
        }
    }

}
