package org.formation.hibernate.projet_jesy_crouvisier.repository;

import org.formation.hibernate.projet_jesy_crouvisier.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
