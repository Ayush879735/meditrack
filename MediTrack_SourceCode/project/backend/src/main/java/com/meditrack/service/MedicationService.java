package com.meditrack.service;

import com.meditrack.dto.MedicationDtos.*;
import com.meditrack.entity.DoseLog;
import com.meditrack.entity.Medication;
import com.meditrack.entity.User;
import com.meditrack.exception.ResourceNotFoundException;
import com.meditrack.repository.DoseLogRepository;
import com.meditrack.repository.MedicationRepository;
import com.meditrack.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MedicationService {

    private final MedicationRepository medicationRepository;
    private final UserRepository userRepository;
    private final DoseLogRepository doseLogRepository;

    public MedicationResponse addMedication(Long userId, MedicationRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Medication medication = Medication.builder()
                .user(user)
                .medicineName(request.getMedicineName())
                .dosage(request.getDosage())
                .frequency(request.getFrequency())
                .reminderTimes(request.getReminderTimes())
                .startDate(request.getStartDate() != null ? request.getStartDate() : LocalDate.now())
                .endDate(request.getEndDate())
                .notes(request.getNotes())
                .active(true)
                .build();

        Medication saved = medicationRepository.save(medication);
        generateUpcomingDoseLogs(saved);

        return toResponse(saved);
    }

    public List<MedicationResponse> getUserMedications(Long userId) {
        return medicationRepository.findByUserId(userId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public void deactivateMedication(Long medicationId, Long userId) {
        Medication medication = medicationRepository.findById(medicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found"));
        if (!medication.getUser().getId().equals(userId)) {
            throw new ResourceNotFoundException("Medication not found for this user");
        }
        medication.setActive(false);
        medicationRepository.save(medication);
    }

    public void markDoseTaken(Long doseLogId, DoseLog.DoseStatus status) {
        DoseLog log = doseLogRepository.findById(doseLogId)
                .orElseThrow(() -> new ResourceNotFoundException("Dose log not found"));
        log.setStatus(status);
        log.setActionTime(LocalDateTime.now());
        doseLogRepository.save(log);
    }

    /** Generates dose log entries (reminders) for the next 7 days based on reminder times. */
    private void generateUpcomingDoseLogs(Medication medication) {
        if (medication.getReminderTimes() == null || medication.getReminderTimes().isEmpty()) return;

        LocalDate today = LocalDate.now();
        for (int day = 0; day < 7; day++) {
            LocalDate date = today.plusDays(day);
            for (LocalTime time : medication.getReminderTimes()) {
                DoseLog log = DoseLog.builder()
                        .medication(medication)
                        .scheduledTime(LocalDateTime.of(date, time))
                        .status(DoseLog.DoseStatus.PENDING)
                        .build();
                doseLogRepository.save(log);
            }
        }
    }

    private MedicationResponse toResponse(Medication m) {
        return new MedicationResponse(
                m.getId(), m.getMedicineName(), m.getDosage(), m.getFrequency(),
                m.getReminderTimes(), m.getStartDate(), m.getEndDate(), m.isActive(), m.getNotes()
        );
    }
}
