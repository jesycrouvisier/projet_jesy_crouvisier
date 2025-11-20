package org.formation.hibernate.projet_jesy_crouvisier.service;

import org.formation.hibernate.projet_jesy_crouvisier.entity.Client;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface ClientService {

    List<Client> getClient();
    Client createClient(Client client);

    Optional<Client> getClient(Long id);

    //List<Client> updateCoffee(Long id, String name);
}
