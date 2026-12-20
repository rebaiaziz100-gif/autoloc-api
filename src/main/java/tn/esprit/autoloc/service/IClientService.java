package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    Client modifierClient(Client client);
    List<Client> afficherToutesClient();
    Client afficherClientById(Long id);
    void supprimerClient(Long id);

    ClientResponseDto ajouterClient(ClientRequestDto dto);
    ClientResponseDto getClientById(Long id);

}
