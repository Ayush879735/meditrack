package com.meditrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * MediTrack - Medication Reminder & Health Tracking Web Application
 * Built in support of UN SDG 3: Good Health and Well-being
 */
@SpringBootApplication
@EnableScheduling
public class MeditrackApplication {
    public static void main(String[] args) {
        SpringApplication.run(MeditrackApplication.class, args);
    }
}
