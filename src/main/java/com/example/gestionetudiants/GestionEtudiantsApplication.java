package com.example.gestionetudiants;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class GestionEtudiantsApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionEtudiantsApplication.class, args);
    }

    @jakarta.annotation.PostConstruct
    public void init() {
        System.out.println("GestionEtudiants is ready.");
    }

    @org.springframework.context.annotation.Bean
    public org.springframework.boot.ApplicationRunner start(EtudiantRepo repo) {
        return args -> {
            java.util.stream.Stream.of(
                new Etudiant(null, "Aloui", "Ahmed", null, "ahmed@example.com", "ahmed123"),
                new Etudiant(null, "Ben Salah", "Sarra", null, "sarra@example.com", "sarra123")
            ).forEach(repo::save);
        };
    }
}
