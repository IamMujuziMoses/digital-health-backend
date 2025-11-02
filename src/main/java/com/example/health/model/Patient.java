package com.example.health.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

/**
 * @author Mujuzi Moses
 */
@Entity
@Table(name = "patients",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"identifier"}),
                @UniqueConstraint(columnNames = {"identifier", "givenName", "familyName"}) },
        indexes = {
                @Index(name = "idx_patient_identifier", columnList = "identifier"),
                @Index(name = "idx_patient_name", columnList = "givenName,familyName") })
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String identifier;

    @NotBlank
    private String givenName;

    @NotBlank
    private String familyName;

    @NotNull
    @Past
    private LocalDate birthDate;

    @NotBlank
    private String gender;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Encounter> encounters = new ArrayList<>();

    public Patient() {
    }

    public Patient(String identifier, String givenName, String familyName,
                   LocalDate birthDate, String gender) {
        this.identifier = identifier;
        this.givenName = givenName;
        this.familyName = familyName;
        this.birthDate = birthDate;
        this.gender = gender;
    }

    public Long getId() { return id; }

    public String getIdentifier() { return identifier; }

    public void setIdentifier(String identifier) { this.identifier = identifier; }

    public String getGivenName() { return givenName; }

    public void setGivenName(String givenName) { this.givenName = givenName; }

    public String getFamilyName() { return familyName; }

    public void setFamilyName(String familyName) { this.familyName = familyName; }

    public LocalDate getBirthDate() { return birthDate; }

    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getGender() { return gender; }

    public void setGender(String gender) { this.gender = gender; }

    public List<Encounter> getEncounters() { return encounters; }

    public void setEncounters(List<Encounter> encounters) { this.encounters = encounters; }

    public void addEncounter(Encounter encounter) {
        encounters.add(encounter);
        encounter.setPatient(this);
    }

    public void removeEncounter(Encounter encounter) {
        encounters.remove(encounter);
        encounter.setPatient(null);
    }
}
