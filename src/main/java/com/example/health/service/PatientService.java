package com.example.health.service;

import java.time.LocalDate;
import java.util.List;

import com.example.health.exception.NotFoundException;
import com.example.health.model.Patient;
import com.example.health.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Mujuzi Moses
 */
@Service
public class PatientService {

    private final PatientRepository repo;

    @Autowired
    public PatientService(PatientRepository repo) {
        this.repo = repo;
    }

    public Patient create(Patient p) {
        return repo.save(p);
    }

    public Patient get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Patient not found"));
    }

    public Patient update(Long id, Patient updated) {
        Patient existing = get(id);
        existing.setFamilyName(updated.getFamilyName());
        existing.setGivenName(updated.getGivenName());
        existing.setBirthDate(updated.getBirthDate());
        existing.setGender(updated.getGender());
        existing.setIdentifier(updated.getIdentifier());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.delete(get(id));
    }

    public List<Patient> search(String family, String given, String identifier, LocalDate from, LocalDate to) {
        if (identifier != null) return repo.findByIdentifier(identifier).map(List::of).orElse(List.of());
        if (family != null) return repo.findByFamilyNameContainingIgnoreCase(family);
        if (given != null) return repo.findByGivenNameContainingIgnoreCase(given);
        if (from != null && to != null) return repo.findByBirthDateBetween(from, to);
        return repo.findAll();
    }
}
