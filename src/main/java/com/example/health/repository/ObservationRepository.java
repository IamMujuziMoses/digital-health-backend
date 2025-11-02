package com.example.health.repository;

import java.util.List;

import com.example.health.model.Observation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Mujuzi Moses
 */
@Repository
public interface ObservationRepository extends JpaRepository<Observation, Long> {
    List<Observation> findByEncounter_Id(Long encounterId);
}
