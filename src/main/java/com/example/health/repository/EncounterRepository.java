package com.example.health.repository;

import java.util.List;
import java.util.Optional;

import com.example.health.model.Encounter;
import com.example.health.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Mujuzi Moses
 */
@Repository
public interface EncounterRepository extends JpaRepository<Encounter, Long> {
    List<Encounter> findByPatient_Id(Long patientId);
    Optional<Encounter> findByIdAndPatient(Long id, Patient patient);
}
