package org.example.servicevoiture.controller;

import org.example.servicevoiture.entities.Client;
import org.example.servicevoiture.entities.Voiture;
import org.example.servicevoiture.repositories.VoitureRepository;
import org.example.servicevoiture.services.ClientService;

import org.example.servicevoiture.services.VoitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/voitures")
public class VoitureController {

    @Autowired
    private VoitureRepository voitureRepository;

    @Autowired
    private VoitureService voitureService;

    @Autowired
    private ClientService clientService;

    // GET all voitures
    @GetMapping
    public ResponseEntity<List<Voiture>> findAll() {
        List<Voiture> voitures = voitureRepository.findAll();
        return ResponseEntity.ok(voitures);
    }

    // GET voiture by ID
    @GetMapping("/{id}")
    public ResponseEntity<Object> findById(@PathVariable Long id) {
        try {
            Voiture voiture = voitureRepository.findById(id)
                    .orElseThrow(() -> new Exception("Voiture Introuvable"));

            // Populate transient Client if needed
            voiture.setClient(clientService.clientById(voiture.getIdClient()));

            return ResponseEntity.ok(voiture);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Voiture not found with ID: " + id);
        }
    }

    // GET voitures by client ID
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<Voiture>> findByClient(@PathVariable Long clientId) {
        List<Voiture> voitures = voitureRepository.findByIdClient(clientId);
        return ResponseEntity.ok(voitures);
    }

    // POST a new voiture for a client
    @PostMapping("/client/{clientId}")
    public ResponseEntity<Object> save(@PathVariable Long clientId, @RequestBody Voiture voiture) {
        try {
            Client client = clientService.clientById(clientId);
            if (client == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Client not found with ID: " + clientId);
            }

            voiture.setIdClient(clientId);
            voiture.setClient(client);
            Voiture saved = voitureService.enregistrerVoiture(voiture);
            return ResponseEntity.ok(saved);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving voiture: " + e.getMessage());
        }
    }

    // PUT update voiture
    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable Long id, @RequestBody Voiture updatedVoiture) {
        try {
            Voiture existing = voitureRepository.findById(id)
                    .orElseThrow(() -> new Exception("Voiture not found with ID: " + id));

            if (updatedVoiture.getMatricule() != null) existing.setMatricule(updatedVoiture.getMatricule());
            if (updatedVoiture.getMarque() != null) existing.setMarque(updatedVoiture.getMarque());
            if (updatedVoiture.getModel() != null) existing.setModel(updatedVoiture.getModel());

            Voiture saved = voitureRepository.save(existing);
            return ResponseEntity.ok(saved);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating voiture: " + e.getMessage());
        }
    }
}
