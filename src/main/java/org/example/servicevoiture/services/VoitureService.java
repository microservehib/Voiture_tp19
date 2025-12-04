package org.example.servicevoiture.services;

import org.example.servicevoiture.entities.Voiture;
import org.springframework.stereotype.Service;

import java.util.List;

public interface VoitureService {
    Voiture enregistrerVoiture(Voiture voiture);
    List<Voiture> getAllVoitures();
    List<Voiture> getVoituresByClient(Long clientId);
}
