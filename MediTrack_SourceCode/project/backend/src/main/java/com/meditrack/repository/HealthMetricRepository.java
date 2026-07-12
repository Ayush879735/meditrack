package com.meditrack.repository;

import com.meditrack.entity.HealthMetric;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HealthMetricRepository extends JpaRepository<HealthMetric, Long> {
    List<HealthMetric> findByUserIdAndTypeOrderByRecordedAtDesc(Long userId, HealthMetric.MetricType type);
    List<HealthMetric> findByUserIdOrderByRecordedAtDesc(Long userId);
}
