package com.example.health.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * @author Mujuzi Moses
 */
@Entity
@Table(name = "observations",
        indexes = {
                @Index(name = "idx_observation_encounter", columnList = "encounter_id"),
                @Index(name = "idx_observation_code", columnList = "code") }
)
public class Observation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "encounter_id", nullable = false)
    @JsonBackReference
    private Encounter encounter;

    @NotBlank
    private String code;   // e.g. "BP", "TEMP", "WEIGHT"

    @NotBlank
    private String obs_value;  // text because some obs are composite, e.g. "120/80"

    private String obs_unit;   // optional

    @NotNull
    private LocalDateTime timestamp;

    public Observation() {}

    public Observation(Encounter encounter, String code, String obs_value, String obs_unit, LocalDateTime timestamp) {
        this.encounter = encounter;
        this.code = code;
        this.obs_value = obs_value;
        this.obs_unit = obs_unit;
        this.timestamp = timestamp;
    }

    // without units
    public Observation(Encounter encounter, String code, String obs_value, LocalDateTime timestamp) {
        this.encounter = encounter;
        this.code = code;
        this.obs_value = obs_value;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public Encounter getEncounter() {
        return encounter;
    }

    public void setEncounter(Encounter encounter) {
        this.encounter = encounter;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getValue() {
        return obs_value;
    }

    public void setValue(String value) {
        this.obs_value = value;
    }

    public String getUnit() {
        return obs_unit;
    }

    public void setUnit(String unit) {
        this.obs_unit = unit;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @JsonProperty("encounterId")
    public Long getEncounterId() {
        return encounter != null ? encounter.getId() : null;
    }

    @JsonProperty("patientId")
    public Long getPatientId() {
        return (encounter != null && encounter.getPatient() != null)
                ? encounter.getPatient().getId()
                : null;
    }
}