package org.formation.hibernate.projet_jesy_crouvisier.controller;

import lombok.RequiredArgsConstructor;
import org.formation.hibernate.projet_jesy_crouvisier.entity.Client;
import org.formation.hibernate.projet_jesy_crouvisier.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ClientController {

    private final ClientService service;

    @GetMapping("client")
    List<Client> getCoffee() {
        return service.getClient();
    }

    @PostMapping("client")
    Client createCoffee(@RequestBody Client client) {
        return service.createClient(client);
    }

    @GetMapping("client/{id}")
    ResponseEntity<Client> getCoffee(@PathVariable Long id) {
        return service.getClient(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /*@PutMapping("client/{id}")
    List<Client> updateCoffee(@PathVariable Long id, String name) {
        return service.updateClient(id, name);
    }*/
}
