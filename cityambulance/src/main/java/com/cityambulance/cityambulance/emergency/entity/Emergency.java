package com.cityambulance.cityambulance.emergency.entity;

import com.cityambulance.cityambulance.ambulance.entity.Ambulance;
import com.cityambulance.cityambulance.common.enums.EmergencyPriority;
import com.cityambulance.cityambulance.common.enums.EmergencyStatus;
import com.cityambulance.cityambulance.user.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.locationtech.jts.geom.Point;

import java.time.LocalDateTime;

@Entity
@Table(name = "emergencies")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Emergency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(updatable = false, nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "citizen_id", nullable = false)
    private User citizen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ambulance_id")
    private Ambulance ambulance;

    @Column(name = "incident_location", columnDefinition = "geography(Point,4326)", nullable = false)
    private Point incidentLocation;

    @Column(name = "hospital_id")
    private Long hospitalId;

    @Column(name = "hospital_location", columnDefinition = "geography(Point,4326)")
    private Point hospitalLocation;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", length = 20, nullable = false)
    private EmergencyPriority priority;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30, nullable = false)
    private EmergencyStatus status;

    @Column(name = "assigned_at")
    private LocalDateTime assignedAt;

    @Column(name = "reached_citizen_at")
    private LocalDateTime reachedCitizenAt;

    @Column(name = "departed_for_hospital_at")
    private LocalDateTime departedForHospitalAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
