package com.meditrack.repository;

import com.meditrack.entity.DoseLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface DoseLogRepository extends JpaRepository<DoseLog, Long> {
    List<DoseLog> findByMedicationIdOrderByScheduledTimeDesc(Long medicationId);
    List<DoseLog> findByMedication_User_IdAndScheduledTimeBetween(Long userId, LocalDateTime start, LocalDateTime end);
    List<DoseLog> findByStatusAndScheduledTimeBefore(DoseLog.DoseStatus status, LocalDateTime time);
}
