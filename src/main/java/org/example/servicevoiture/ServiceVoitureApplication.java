package org.example.servicevoiture;

import org.example.servicevoiture.entities.Client;
import org.example.servicevoiture.entities.Voiture;
import org.example.servicevoiture.repositories.VoitureRepository;
import org.example.servicevoiture.services.ClientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ServiceVoitureApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceVoitureApplication.class, args);
    }

    @Bean
    CommandLineRunner initialiserBaseH2(VoitureRepository voitureRepository, ClientService clientService){
        return args -> {
            try {
                // Récupérer les clients via le service
                Client c1 = clientService.clientById(2L);
                Client c2 = clientService.clientById(1L);

                // Affichage pour debug
                System.out.println("**************************");
                System.out.println("Client 1 - Id : " + c2.getId() + ", Nom : " + c2.getNom());
                System.out.println("Client 2 - Id : " + c1.getId() + ", Nom : " + c1.getNom() + ", Age : " + c1.getAge());
                System.out.println("**************************");

                // Enregistrer des voitures en base (ID généré automatiquement)
                voitureRepository.save(new Voiture(null, "Toyota", "A 25 333", "Corolla", c2.getId()));
                voitureRepository.save(new Voiture(null, "Renault", "B 6 3456", "Megane", c2.getId()));
                voitureRepository.save(new Voiture(null, "Peugeot", "A 55 4444", "301", c1.getId()));


            } catch (Exception e) {
                System.err.println("Impossible de récupérer les clients ou d'initialiser les voitures : " + e.getMessage());
                e.printStackTrace();
            }
        };
    }
}
