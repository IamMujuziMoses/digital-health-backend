package com.example.health.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * @author Mujuzi Moses
 */
@Entity
@Table(name = "encounters",
        indexes = {
                @Index(name = "idx_encounter_patient", columnList = "patient_id"),
                @Index(name = "idx_encounter_start_time", columnList = "startTime") }
)
public class Encounter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    @JsonBackReference
    private Patient patient;

    @OneToMany(mappedBy = "encounter", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Observation> observations = new ArrayList<>();

    @NotNull
    private LocalDateTime startTime;

    private LocalDateTime endTime;

    @NotBlank
    private String encounterClass;

    public Encounter() {
    }

    public Encounter(Patient patient, LocalDateTime startTime, LocalDateTime endTime, String encounterClass) {
        this.patient = patient;
        this.startTime = startTime;
        this.endTime = endTime;
        this.encounterClass = encounterClass;
    }

    public Long getId() { return id; }

    public Patient getPatient() { return patient; }

    public void setPatient(Patient patient) { this.patient = patient; }

    public List<Observation> getObservations() {
        return observations;
    }

    public void setObservations(List<Observation> observations) {
        this.observations = observations;
    }

    public LocalDateTime getStart() { return startTime; }

    public void setStart(LocalDateTime start) { this.startTime = start; }

    public LocalDateTime getEnd() { return endTime; }

    public void setEnd(LocalDateTime end) { this.endTime = end; }

    public String getEncounterClass() { return encounterClass; }

    public void setEncounterClass(String encounterClass) { this.encounterClass = encounterClass; }

    @JsonProperty("patientId")
    public Long getPatientId() {
        return patient != null ? patient.getId() : null;
    }
}
