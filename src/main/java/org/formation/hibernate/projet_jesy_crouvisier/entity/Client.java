package org.formation.hibernate.projet_jesy_crouvisier.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue
    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private int postalCode;
    private String ville;
    private int telephone;

    public Client(String nom, String prenom, String adresse, int postalCode, String ville, int telephone) {

        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.postalCode = postalCode;
        this.ville = ville;
        this.telephone = telephone;

    }
}
