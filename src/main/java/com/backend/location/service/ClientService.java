package com.backend.location.service;


import com.backend.location.dto.basic.ClientBasicDTO;
import com.backend.location.dto.full.ClientFullDTO;
import com.backend.location.entity.Client;
import com.backend.location.repository.ClientRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;
    private final ModelMapper modelMapper;

    public ClientFullDTO ajouterClient(ClientFullDTO clientFullDTO){


        Client clientToSave= modelMapper.map(clientFullDTO, Client.class);
        Client  clientSaved = clientRepository.save(clientToSave);
        ClientFullDTO clientReturned = modelMapper.map(clientSaved, ClientFullDTO.class);
        return clientReturned;
    }

    public String supprimerClient(Long idClient){

        if (clientRepository.existsById(idClient)){
            clientRepository.deleteById(idClient);
            return "Suppression reussite";
        }else {
            return "Client inexistant";
        }
    }

    public ClientFullDTO modifierClient(Long idClient, ClientFullDTO clientFullDTO){

       Client clientExistant = clientRepository.findById(idClient).orElse(null);

        if (clientExistant != null){

            modelMapper.map(clientFullDTO, clientExistant);
            Client clientUpdatedSaved = clientRepository.save(clientExistant);
            ClientFullDTO clientUpdatedReturned = modelMapper.map(clientUpdatedSaved, ClientFullDTO.class);
            return clientUpdatedReturned;
        }else {
            return null;
        }
    }

    public ClientFullDTO rechercherClient(Long idClient){

        return clientRepository.findById(idClient)
                .map(client -> modelMapper.map(client, ClientFullDTO.class))
                .orElse(null);
    }

    public List<ClientBasicDTO> listerclient(){

        return clientRepository.findAll()
                .stream()
                .map(client -> modelMapper.map(client, ClientBasicDTO.class))
                .toList();

    }
}
