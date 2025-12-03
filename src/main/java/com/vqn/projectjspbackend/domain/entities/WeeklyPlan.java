package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "WeeklyPlans", schema = "dbo")
public class WeeklyPlan {
    @Id
    @UuidGenerator
    @Column(name = "PlanID", nullable = false)
    private UUID id;

    @Nationalized
    @Lob
    @Column(name = "PlanName")
    private String planName;

    @Nationalized
    @Lob
    @Column(name = "Description")
    private String description;

    @Column(name = "WeekNumber")
    private Integer weekNumber;

    @Column(name = "\"Year\"")
    private Integer year;

    @Column(name = "StartDate")
    private LocalDate startDate;

    @Column(name = "EndDate")
    private LocalDate endDate;

    @ColumnDefault("1")
    @Column(name = "IsActive")
    private Boolean isActive;

}