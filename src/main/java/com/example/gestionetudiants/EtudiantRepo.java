package com.example.gestionetudiants;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "etudiants")
public interface EtudiantRepo extends CrudRepository<Etudiant, Integer> {

}