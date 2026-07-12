package com.meditrack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "health_metrics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthMetric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    private MetricType type; // BLOOD_PRESSURE, BLOOD_SUGAR, WEIGHT, HEART_RATE, TEMPERATURE

    private Double primaryValue;   // e.g. systolic, sugar level, weight, heart rate
    private Double secondaryValue; // e.g. diastolic (nullable for other types)

    private String unit; // mmHg, mg/dL, kg, bpm

    @Builder.Default
    private LocalDateTime recordedAt = LocalDateTime.now();

    private String notes;

    public enum MetricType {
        BLOOD_PRESSURE, BLOOD_SUGAR, WEIGHT, HEART_RATE, TEMPERATURE
    }
}
