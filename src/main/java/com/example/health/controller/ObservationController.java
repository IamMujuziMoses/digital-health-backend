package com.example.health.controller;

import java.util.List;

import com.example.health.model.Observation;
import com.example.health.service.ObservationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Mujuzi Moses
 */
@RestController
@RequestMapping("/api/encounters/{encounterId}/observations")
public class ObservationController {

    @Autowired
    private ObservationService obsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Observation create(@PathVariable Long encounterId, @RequestBody @Valid Observation obs) {
        return obsService.create(encounterId, obs);
    }

    @GetMapping
    public List<Observation> list(@PathVariable Long encounterId) {
        return obsService.getByEncounter(encounterId);
    }

    @GetMapping("/{id}")
    public Observation get(@PathVariable Long id) {
        return obsService.get(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        obsService.delete(id);
    }
}
