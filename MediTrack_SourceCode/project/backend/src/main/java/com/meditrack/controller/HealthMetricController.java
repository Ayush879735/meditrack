package com.meditrack.controller;

import com.meditrack.dto.HealthMetricDtos.*;
import com.meditrack.entity.HealthMetric;
import com.meditrack.service.HealthMetricService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/health-metrics")
@RequiredArgsConstructor
public class HealthMetricController {

    private final HealthMetricService healthMetricService;

    @PostMapping
    public ResponseEntity<HealthMetricResponse> logMetric(Authentication auth,
                                                            @Valid @RequestBody HealthMetricRequest request) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(healthMetricService.logMetric(userId, request));
    }

    @GetMapping
    public ResponseEntity<List<HealthMetricResponse>> getMyMetrics(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(healthMetricService.getUserMetrics(userId));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<HealthMetricResponse>> getMyMetricsByType(Authentication auth,
                                                                          @PathVariable HealthMetric.MetricType type) {
        Long userId = (Long) auth.getPrincipal();
        return ResponseEntity.ok(healthMetricService.getUserMetricsByType(userId, type));
    }
}
