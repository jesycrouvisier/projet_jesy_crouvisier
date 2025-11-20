package org.formation.hibernate.projet_jesy_crouvisier.service;


import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.formation.hibernate.projet_jesy_crouvisier.entity.Client;
import org.formation.hibernate.projet_jesy_crouvisier.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repo;

    @PostConstruct
    private void initDB() {
        repo.saveAll(List.of(
                new Client("Crouvisier", "Jesy","rue VOlatire", 92400, "KB", 06),
                new Client("Jean", "David","rue VOlatire", 92400, "KB", 07)));
    }

    @Override
    public List<Client> getClient() {
        return repo.findAll();
    }

    @Override
    public Client createClient(Client client) {
        return repo.save(client);
    }

    @Override
    public Optional<Client> getClient(Long id) {
        return repo.findById(id);
    }

    /*public List<Client> updateCleint(Long id, String name) {
        repo.findById(id).ifPresent(coffee -> {coffee.setName(name);});
        return repo.findAll();
    }*/
}
