package com.meditrack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "dose_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoseLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medication_id", nullable = false)
    private Medication medication;

    private LocalDateTime scheduledTime;

    private LocalDateTime actionTime;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private DoseStatus status = DoseStatus.PENDING;

    public enum DoseStatus {
        PENDING, TAKEN, MISSED, SKIPPED
    }
}
