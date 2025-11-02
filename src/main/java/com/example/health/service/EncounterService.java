package com.example.health.service;

import java.util.List;

import com.example.health.exception.NotFoundException;
import com.example.health.model.Encounter;
import com.example.health.model.Patient;
import com.example.health.repository.EncounterRepository;
import com.example.health.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Mujuzi Moses
 */
@Service
public class EncounterService {

    private final EncounterRepository encounterRepo;
    private final PatientRepository patientRepo;

    @Autowired
    public EncounterService(EncounterRepository encounterRepo, PatientRepository patientRepo) {
        this.encounterRepo = encounterRepo;
        this.patientRepo = patientRepo;
    }

    /**
     * Create a new encounter for a given patient.
     */
    public Encounter create(Long patientId, Encounter encounter) {
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new NotFoundException("Patient not found with id: " + patientId));

        encounter.setPatient(patient);
        return encounterRepo.save(encounter);
    }

    /**
     * Retrieve an encounter by ID.
     */
    public Encounter get(Long id) {
        return encounterRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Encounter not found with id: " + id));
    }

    /**
     * Update an encounter.
     */
    public Encounter update(Long id, Encounter updated) {
        Encounter existing = get(id);
        existing.setStart(updated.getStart());
        existing.setEnd(updated.getEnd());
        existing.setEncounterClass(updated.getEncounterClass());
        return encounterRepo.save(existing);
    }

    /**
     * Delete an encounter.
     */
    public void delete(Long id) {
        Encounter encounter = get(id);
        encounterRepo.delete(encounter);
    }

    /**
     * Get all encounters for a given patient.
     */
    public List<Encounter> getByPatient(Long patientId) {
        if (!patientRepo.existsById(patientId)) {
            throw new NotFoundException("Patient not found with id: " + patientId);
        }
        return encounterRepo.findByPatientId(patientId);
    }

    /**
     * List all encounters in the system.
     */
    public List<Encounter> getAll() {
        return encounterRepo.findAll();
    }
}
