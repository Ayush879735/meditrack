package com.meditrack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Medication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String medicineName;

    private String dosage; // e.g. "500mg", "1 tablet"

    @Enumerated(EnumType.STRING)
    private FrequencyType frequency; // ONCE_DAILY, TWICE_DAILY, THRICE_DAILY, WEEKLY, AS_NEEDED

    @ElementCollection
    @CollectionTable(name = "medication_reminder_times", joinColumns = @JoinColumn(name = "medication_id"))
    @Column(name = "reminder_time")
    @Builder.Default
    private List<LocalTime> reminderTimes = new ArrayList<>();

    private LocalDate startDate;

    private LocalDate endDate;

    private String notes;

    @Builder.Default
    private boolean active = true;

    @OneToMany(mappedBy = "medication", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<DoseLog> doseLogs = new ArrayList<>();

    public enum FrequencyType {
        ONCE_DAILY, TWICE_DAILY, THRICE_DAILY, WEEKLY, AS_NEEDED
    }
}
