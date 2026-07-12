package com.meditrack.dto;

import com.meditrack.entity.Medication;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class MedicationDtos {

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class MedicationRequest {
        @NotBlank private String medicineName;
        private String dosage;
        @NotNull private Medication.FrequencyType frequency;
        private List<LocalTime> reminderTimes;
        private LocalDate startDate;
        private LocalDate endDate;
        private String notes;
    }

    @Data @AllArgsConstructor
    public static class MedicationResponse {
        private Long id;
        private String medicineName;
        private String dosage;
        private Medication.FrequencyType frequency;
        private List<LocalTime> reminderTimes;
        private LocalDate startDate;
        private LocalDate endDate;
        private boolean active;
        private String notes;
    }
}
