package com.example.gestionetudiants;

import com.example.gestionetudiants.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.core.annotation.HandleAfterCreate;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

@Component
@RepositoryEventHandler
public class EtudiantEventHandler {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @HandleAfterCreate
    public void handleEtudiantAfterCreate(Etudiant etudiant) {
        System.out.println("Sending message to RabbitMQ for student: " + etudiant.getNom());
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, "New student created: " + etudiant.getNom() + " " + etudiant.getPrenom());
    }
}
