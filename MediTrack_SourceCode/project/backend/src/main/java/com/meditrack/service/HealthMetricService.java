package com.meditrack.service;

import com.meditrack.dto.HealthMetricDtos.*;
import com.meditrack.entity.HealthMetric;
import com.meditrack.entity.User;
import com.meditrack.exception.ResourceNotFoundException;
import com.meditrack.repository.HealthMetricRepository;
import com.meditrack.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HealthMetricService {

    private final HealthMetricRepository healthMetricRepository;
    private final UserRepository userRepository;

    public HealthMetricResponse logMetric(Long userId, HealthMetricRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        HealthMetric metric = HealthMetric.builder()
                .user(user)
                .type(request.getType())
                .primaryValue(request.getPrimaryValue())
                .secondaryValue(request.getSecondaryValue())
                .unit(request.getUnit())
                .notes(request.getNotes())
                .build();

        HealthMetric saved = healthMetricRepository.save(metric);
        return toResponse(saved);
    }

    public List<HealthMetricResponse> getUserMetrics(Long userId) {
        return healthMetricRepository.findByUserIdOrderByRecordedAtDesc(userId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<HealthMetricResponse> getUserMetricsByType(Long userId, HealthMetric.MetricType type) {
        return healthMetricRepository.findByUserIdAndTypeOrderByRecordedAtDesc(userId, type).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private HealthMetricResponse toResponse(HealthMetric m) {
        return new HealthMetricResponse(
                m.getId(), m.getType(), m.getPrimaryValue(), m.getSecondaryValue(),
                m.getUnit(), m.getRecordedAt(), m.getNotes()
        );
    }
}
