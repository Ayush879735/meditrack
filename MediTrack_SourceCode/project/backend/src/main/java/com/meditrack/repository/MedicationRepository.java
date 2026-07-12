package com.meditrack.repository;

import com.meditrack.entity.Medication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicationRepository extends JpaRepository<Medication, Long> {
    List<Medication> findByUserIdAndActiveTrue(Long userId);
    List<Medication> findByUserId(Long userId);
}
