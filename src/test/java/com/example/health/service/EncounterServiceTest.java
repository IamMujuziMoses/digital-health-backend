package com.example.health.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.example.health.exception.NotFoundException;
import com.example.health.model.Encounter;
import com.example.health.model.Patient;
import com.example.health.repository.EncounterRepository;
import com.example.health.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author Mujuzi Moses
 */
@SpringBootTest
@Transactional
@ActiveProfiles("test")
public class EncounterServiceTest {

    @Autowired
    private EncounterService encounterService;

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private EncounterRepository encounterRepo;

    private Patient testPatient;

    @BeforeEach
    void setup() {
        // Test patient
        Patient p = new Patient("P001", "John", "Doe", LocalDate.of(1985, 5, 10), "male");
        testPatient = patientRepo.save(p);
    }

    @Test
    void createEncounter_shouldPersistAndLink() {
        Encounter e = new Encounter();
        e.setStart(LocalDateTime.now()); // <- changed
        e.setEncounterClass("outpatient");

        Encounter saved = encounterService.createEncounter(testPatient.getId(), e);
        assertNotNull(saved.getId());
        assertEquals(testPatient.getId(), saved.getPatient().getId());
    }

    @Test
    void getEncounter_shouldReturnExisting() {
        Encounter e = new Encounter(testPatient, LocalDateTime.now(), null, "emergency");
        e = encounterRepo.save(e);

        Encounter found = encounterService.getEncounterByIdAndPatientId(e.getId(), testPatient.getId());
        assertEquals("emergency", found.getEncounterClass());
    }

    @Test
    void getEncounter_shouldThrowNotFound() {
        assertThrows(NotFoundException.class, () -> encounterService.getEncounterByIdAndPatientId(999L, testPatient.getId()));
    }

    @Test
    void updateEncounter_shouldModify() {
        Encounter e = encounterRepo.save(new Encounter(testPatient, LocalDateTime.now(), null, "triage"));
        e.setEncounterClass("follow-up");

        Encounter updated = encounterService.updateEncounter(testPatient.getId(), e.getId(), e);
        assertEquals("follow-up", updated.getEncounterClass());
    }

    @Test
    void deleteEncounter_shouldRemove() {
        Encounter e = encounterRepo.save(new Encounter(testPatient, LocalDateTime.now(), null, "outpatient"));
        Long id = e.getId();

        encounterService.deleteEncounter(testPatient.getId(), id);

        assertThrows(NotFoundException.class, () -> encounterService.getEncountersByPatientId(testPatient.getId()));
    }

    @Test
    void getByPatient_shouldReturnAllEncounters() {
        encounterRepo.save(new Encounter(testPatient, LocalDateTime.now(), null, "consultation"));
        encounterRepo.save(new Encounter(testPatient, LocalDateTime.now(), null, "follow-up"));

        List<Encounter> encounters = encounterService.getEncountersByPatientId(testPatient.getId());
        assertEquals(2, encounters.size());
    }

    @Test
    void getByPatient_shouldThrowIfPatientMissing() {
        assertThrows(NotFoundException.class, () -> encounterService.getEncountersByPatientId(999L));
    }
}