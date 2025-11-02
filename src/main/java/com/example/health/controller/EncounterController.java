package com.example.health.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.example.health.model.Encounter;
import com.example.health.model.Observation;
import com.example.health.service.EncounterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/api/patients/{patientId}/encounters")
public class EncounterController {

    @Autowired
    private EncounterService encounterService;

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllEncounters(@PathVariable Long patientId) {
        List<Encounter> encounters = encounterService.getEncountersByPatientId(patientId);
        // Map encounters to response DTO hiding observation IDs if needed
        List<Map<String, Object>> response = encounters.stream()
                .map(this::mapEncounterToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{encounterId}")
    public ResponseEntity<Map<String, Object>> getEncounter(
            @PathVariable Long patientId,
            @PathVariable Long encounterId) {

        Encounter encounter = encounterService.getEncounterByIdAndPatientId(encounterId, patientId);
        return ResponseEntity.ok(mapEncounterToResponse(encounter));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createEncounter(
            @PathVariable Long patientId,
            @RequestBody @Valid Encounter encounterRequest) {

        Encounter created = encounterService.createEncounter(patientId, encounterRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapEncounterToResponse(created));
    }

    @PutMapping("/{encounterId}")
    public ResponseEntity<Map<String, Object>> updateEncounter(
            @PathVariable Long patientId,
            @PathVariable Long encounterId,
            @RequestBody @Valid Encounter encounterRequest) {

        Encounter updated = encounterService.updateEncounter(patientId, encounterId, encounterRequest);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(mapEncounterToResponse(updated));
    }

    @DeleteMapping("/{encounterId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEncounter(
            @PathVariable Long patientId,
            @PathVariable Long encounterId) {

        encounterService.deleteEncounter(patientId, encounterId);
    }

    private Map<String, Object> mapEncounterToResponse(Encounter encounter) {
        Map<String, Object> encounterResponse = new HashMap<>();
        encounterResponse.put("id", encounter.getId());
        encounterResponse.put("startTime", encounter.getStart());
        encounterResponse.put("endTime", encounter.getEnd());
        encounterResponse.put("encounterClass", encounter.getEncounterClass());

        List<Map<String, Object>> obsResponse = new ArrayList<>();
        int localId = 1;
        for (Observation obs : encounter.getObservations()) {
            Map<String, Object> o = new HashMap<>();
            o.put("id", localId++);
            o.put("code", obs.getCode());
            o.put("timestamp", obs.getTimestamp());
            o.put("value", obs.getValue());
            o.put("unit", obs.getUnit());
            obsResponse.add(o);
        }
        encounterResponse.put("observations", obsResponse);

        return encounterResponse;
    }
}
