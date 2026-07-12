package com.meditrack.service;

import com.meditrack.entity.DoseLog;
import com.meditrack.repository.DoseLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Runs periodically to:
 *  1. Send email reminders for doses due in the next few minutes.
 *  2. Mark doses that were never confirmed as MISSED, so adherence reports stay accurate.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ReminderSchedulerService {

    private final DoseLogRepository doseLogRepository;
    private final JavaMailSender mailSender;

    // Runs every 5 minutes
    @Scheduled(fixedRate = 5 * 60 * 1000)
    public void sendDueReminders() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime windowEnd = now.plusMinutes(5);

        List<DoseLog> dueLogs = doseLogRepository
                .findByStatusAndScheduledTimeBefore(DoseLog.DoseStatus.PENDING, windowEnd);

        for (DoseLog log : dueLogs) {
            if (log.getScheduledTime().isAfter(now.minusMinutes(1))) {
                sendReminderEmail(log);
            }
        }
    }

    // Runs every hour: anything more than 2 hours overdue and still PENDING becomes MISSED
    @Scheduled(fixedRate = 60 * 60 * 1000)
    public void markMissedDoses() {
        LocalDateTime cutoff = LocalDateTime.now().minusHours(2);
        List<DoseLog> overdue = doseLogRepository
                .findByStatusAndScheduledTimeBefore(DoseLog.DoseStatus.PENDING, cutoff);

        for (DoseLog doseLog : overdue) {
            doseLog.setStatus(DoseLog.DoseStatus.MISSED);
        }
        doseLogRepository.saveAll(overdue);
        if (!overdue.isEmpty()) {
            log.info("Marked {} dose(s) as MISSED", overdue.size());
        }
    }

    private void sendReminderEmail(DoseLog doseLog) {
        try {
            String toEmail = doseLog.getMedication().getUser().getEmail();
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(toEmail);
            message.setSubject("MediTrack Reminder: Time to take " + doseLog.getMedication().getMedicineName());
            message.setText("Hi " + doseLog.getMedication().getUser().getFullName() + ",\n\n"
                    + "This is a reminder to take " + doseLog.getMedication().getMedicineName()
                    + " (" + doseLog.getMedication().getDosage() + ") scheduled for "
                    + doseLog.getScheduledTime() + ".\n\nStay healthy!\n- MediTrack");
            mailSender.send(message);
        } catch (Exception e) {
            log.warn("Failed to send reminder email: {}", e.getMessage());
        }
    }
}
