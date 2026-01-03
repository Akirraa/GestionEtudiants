package com.example.gestionetudiants;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class Etudiant implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtudiant;

    private String nom;
    private String prenom;
    private Date dateNaissance;
    private String email;
    private String password;


    public Etudiant() {
        super();
    }

    public Etudiant(String nom, String prenom) {
        super();
        this.nom = nom;
        this.prenom = prenom;
    }
}
