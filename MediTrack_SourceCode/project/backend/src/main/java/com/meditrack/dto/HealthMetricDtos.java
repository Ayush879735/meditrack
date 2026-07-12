package com.meditrack.dto;

import com.meditrack.entity.HealthMetric;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public class HealthMetricDtos {

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class HealthMetricRequest {
        @NotNull private HealthMetric.MetricType type;
        @NotNull private Double primaryValue;
        private Double secondaryValue;
        private String unit;
        private String notes;
    }

    @Data @AllArgsConstructor
    public static class HealthMetricResponse {
        private Long id;
        private HealthMetric.MetricType type;
        private Double primaryValue;
        private Double secondaryValue;
        private String unit;
        private LocalDateTime recordedAt;
        private String notes;
    }
}
