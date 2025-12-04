package org.example.servicevoiture.repositories;

import org.example.servicevoiture.entities.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VoitureRepository extends JpaRepository<Voiture, Long> {
    // Optional: you can define custom query methods here if needed
    List<Voiture> findByIdClient(Long clientId);
}
