package com.example.health.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.util.List;

import com.example.health.exception.NotFoundException;
import com.example.health.model.Patient;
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
public class PatientServiceTest {

    @Autowired
    private PatientService patientService;

    @Autowired
    private PatientRepository patientRepo;

    private Patient testPatient;

    @BeforeEach
    void setup() {
        // Test patient
        Patient p = new Patient("P001", "John", "Doe", LocalDate.of(1985, 5, 10), "male");
        testPatient = patientRepo.save(p);
    }

    @Test
    void createPatient_shouldPersist() {
        Patient newPatient = new Patient("P002", "Jane", "Smith", LocalDate.of(1990, 3, 15), "female");
        Patient saved = patientService.create(newPatient);
        assertNotNull(saved.getId());
        assertEquals("Jane", saved.getGivenName());
    }

    @Test
    void getPatient_shouldReturnExisting() {
        Patient found = patientService.get(testPatient.getId());
        assertEquals("John", found.getGivenName());
    }

    @Test
    void getPatient_shouldThrowNotFound() {
        assertThrows(NotFoundException.class, () -> patientService.get(999L));
    }

    @Test
    void updatePatient_shouldModify() {
        testPatient.setFamilyName("Updated");
        Patient updated = patientService.update(testPatient.getId(), testPatient);
        assertEquals("Updated", updated.getFamilyName());
    }

    @Test
    void deletePatient_shouldRemove() {
        patientService.delete(testPatient.getId());
        assertThrows(NotFoundException.class, () -> patientService.get(testPatient.getId()));
    }

    @Test
    void searchPatients_byIdentifier() {
        List<Patient> results = patientService.search(null, null, "P001", null, null);
        assertEquals(1, results.size());
        assertEquals("John", results.get(0).getGivenName());
    }
}
