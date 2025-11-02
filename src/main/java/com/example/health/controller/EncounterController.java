package com.example.health.controller;

import java.util.List;

import com.example.health.model.Encounter;
import com.example.health.service.EncounterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Mujuzi Moses
 */
@RestController
@RequestMapping("/api/encounters")
public class EncounterController {

    @Autowired
    private EncounterService encounterService;

    @PostMapping("/patient/{patientId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Encounter create(@PathVariable Long patientId, @RequestBody Encounter encounter) {
        return encounterService.create(patientId, encounter);
    }

    @GetMapping("/{id}")
    public Encounter get(@PathVariable Long id) {
        return encounterService.get(id);
    }

    @PutMapping("/{id}")
    public Encounter update(@PathVariable Long id, @RequestBody Encounter encounter) {
        return encounterService.update(id, encounter);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        encounterService.delete(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<Encounter> getByPatient(@PathVariable Long patientId) {
        return encounterService.getByPatient(patientId);
    }

    @GetMapping
    public List<Encounter> getAll() {
        return encounterService.getAll();
    }
}
