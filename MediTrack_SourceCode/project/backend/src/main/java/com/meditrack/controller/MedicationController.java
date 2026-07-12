package com.meditrack.controller;

import com.meditrack.dto.MedicationDtos.*;
import com.meditrack.entity.DoseLog;
import com.meditrack.service.MedicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medications")
@RequiredArgsConstructor
public class MedicationController {

    private final MedicationService medicationService;

    @PostMapping
    public ResponseEntity<MedicationResponse> addMedication(Authentication auth,
                                                              @Valid @RequestBody MedicationRequest request) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(medicationService.addMedication(userId, request));
    }

    @GetMapping
    public ResponseEntity<List<MedicationResponse>> getMyMedications(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(medicationService.getUserMedications(userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivateMedication(Authentication auth, @PathVariable Long id) {
        Long userId = (Long) auth.getPrincipal();
        medicationService.deactivateMedication(id, userId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/dose-logs/{doseLogId}")
    public ResponseEntity<Void> markDose(@PathVariable Long doseLogId,
                                          @RequestParam DoseLog.DoseStatus status) {
        medicationService.markDoseTaken(doseLogId, status);
        return ResponseEntity.ok().build();
    }
}
