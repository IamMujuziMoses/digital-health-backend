package com.example.health.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.example.health.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Mujuzi Moses
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByFamilyNameContainingIgnoreCase(String familyName);
    List<Patient> findByGivenNameContainingIgnoreCase(String givenName);
    Optional<Patient> findByIdentifier(String identifier);
    List<Patient> findByBirthDateBetween(LocalDate start, LocalDate end);
}
