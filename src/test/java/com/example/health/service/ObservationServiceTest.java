package com.example.health.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.example.health.exception.NotFoundException;
import com.example.health.model.Encounter;
import com.example.health.model.Observation;
import com.example.health.model.Patient;
import com.example.health.repository.EncounterRepository;
import com.example.health.repository.ObservationRepository;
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
public class ObservationServiceTest {

    @Autowired
    private ObservationService obsService;

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private EncounterRepository encounterRepo;

    @Autowired
    private ObservationRepository observationRepo;

    private Encounter testEncounter;

    private Long encounterId;

    @BeforeEach
    void setup() {
        Patient p = patientRepo.save(new Patient("ID-100", "John", "Doe",
                LocalDate.of(1990, 1, 1), "M"));

        testEncounter= encounterRepo.save(new Encounter(p,
                LocalDateTime.of(2025, 1, 1, 10, 0), null, "OUTPATIENT"));

        encounterId = testEncounter.getId();
    }

    @Test
    void createObservation_shouldPass() {
        Observation obs = new Observation();
        obs.setCode("HR");
        obs.setValue("80 bpm");
        obs.setTimestamp(LocalDateTime.of(2025, 1, 1, 10, 30));

        Observation saved = obsService.create(encounterId, obs);
        assertNotNull(saved.getId());
        assertEquals("HR", saved.getCode());
    }

    @Test
    void createObservation_shouldFailOnMissingEncounter() {
        Observation obs = new Observation();
        obs.setCode("BP");
        obs.setValue("120/80");
        obs.setTimestamp(LocalDateTime.now());

        assertThrows(NotFoundException.class,
                () -> obsService.create(9999L, obs));
    }

    @Test
    void getObservation_shouldListByEncounter() {
        obsService.create(encounterId, new Observation(testEncounter, "TEMP", "37.0 °C", "Celsius", LocalDateTime.now()));
        obsService.create(encounterId, new Observation(testEncounter, "BP", "120/80", LocalDateTime.now()));

        List<Observation> all = obsService.getByEncounter(encounterId);

        assertEquals(2, all.size());
    }
}
