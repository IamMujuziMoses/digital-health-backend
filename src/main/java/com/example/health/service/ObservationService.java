package com.example.health.service;

import java.util.List;

import com.example.health.exception.NotFoundException;
import com.example.health.model.Encounter;
import com.example.health.model.Observation;
import com.example.health.repository.EncounterRepository;
import com.example.health.repository.ObservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Mujuzi Moses
 */
@Service
public class ObservationService {

    private final ObservationRepository observationRepo;
    private final EncounterRepository encounterRepo;

    @Autowired
    public ObservationService(ObservationRepository observationRepo, EncounterRepository encounterRepo) {
        this.observationRepo = observationRepo;
        this.encounterRepo = encounterRepo;
    }

    /**
     * Create a new observation for a given encounter.
     */
    public Observation create(Long encounterId, Observation obs) {
        Encounter encounter = encounterRepo.findById(encounterId)
                .orElseThrow(() -> new NotFoundException("Encounter not found with id: " + encounterId));

        obs.setEncounter(encounter);
        return observationRepo.save(obs);
    }

    /**
     * Retrieve an observation by ID.
     */
    public Observation get(Long id) {
        return observationRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Observation not found with id: " + id));
    }

    /**
     * Get all observations for a given encounter.
     */
    public List<Observation> getByEncounter(Long encounterId) {
        if (!encounterRepo.existsById(encounterId)) {
            throw new NotFoundException("Encounter not found with id: " + encounterId);
        }
        return observationRepo.findByEncounter_Id(encounterId);
    }

    /**
     * Delete an observation.
     */
    public void delete(Long id) {
        Observation obs = get(id);
        observationRepo.delete(obs);
    }
}