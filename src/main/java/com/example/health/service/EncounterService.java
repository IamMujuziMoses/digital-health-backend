package com.example.health.service;

import java.util.List;

import com.example.health.exception.NotFoundException;
import com.example.health.model.Encounter;
import com.example.health.model.Observation;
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

    private final EncounterRepository encounterRepository;
    private final PatientRepository patientRepository;

    @Autowired
    public EncounterService(EncounterRepository encounterRepository, PatientRepository patientRepository) {
        this.encounterRepository = encounterRepository;
        this.patientRepository = patientRepository;
    }

    public List<Encounter> getEncountersByPatientId(Long patientId) {
        if (!patientRepository.existsById(patientId)) {
            throw new NotFoundException("Patient not found with id: " + patientId);
        }
        List<Encounter> encounters = encounterRepository.findByPatient_Id(patientId);
        if (encounters.isEmpty()) {
            throw new NotFoundException("No encounters found for patient " + patientId);
        }
        return encounters;
    }

    public Encounter getEncounterByIdAndPatientId(Long encounterId, Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new NotFoundException("Patient not found with ID " + patientId));
        return encounterRepository.findByIdAndPatient(encounterId, patient)
                .orElseThrow(() -> new NotFoundException(
                        "Encounter not found with ID " + encounterId + " for patient " + patientId));
    }

    public Encounter createEncounter(Long patientId, Encounter encounterRequest) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new NotFoundException("Patient not found with ID " + patientId));
        encounterRequest.setPatient(patient);

        if (encounterRequest.getObservations() != null) {
            for (Observation obs : encounterRequest.getObservations()) {
                obs.setEncounter(encounterRequest);
            }
        }

        return encounterRepository.save(encounterRequest);
    }

    public void deleteEncounter(Long patientId, Long encounterId) {
        Encounter encounter = getEncounterByIdAndPatientId(encounterId, patientId);
        encounterRepository.delete(encounter);
    }

    public Encounter updateEncounter(Long patientId, Long encounterId, Encounter updatedEncounter) {
        Encounter existing = getEncounterByIdAndPatientId(encounterId, patientId);
        existing.setStart(updatedEncounter.getStart());
        existing.setEnd(updatedEncounter.getEnd());
        existing.setEncounterClass(updatedEncounter.getEncounterClass());
        return encounterRepository.save(existing);
    }
}
