package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
@Table(name = "UserPersonalPlans", schema = "dbo")
public class UserPersonalPlan {
    @Id
    @UuidGenerator
    @Column(name = "UserPlanID", nullable = false)
    private UUID id;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "UserID", nullable = false, length = 50)
    private String userID;

    @Nationalized
    @Lob
    @Column(name = "PlanName")
    private String planName;

    @Column(name = "StartDate")
    private LocalDate startDate;

    @Column(name = "EndDate")
    private LocalDate endDate;

    @ColumnDefault("1")
    @Column(name = "IsActive")
    private Boolean isActive;

}