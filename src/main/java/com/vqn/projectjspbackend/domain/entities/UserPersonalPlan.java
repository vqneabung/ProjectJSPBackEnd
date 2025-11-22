package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "UserPersonalPlans", schema = "dbo")
public class UserPersonalPlan {
    @Id
    @Size(max = 50)
    @Column(name = "UserPlanID", nullable = false, length = 50)
    @UuidGenerator
    private String userPlanID;

    @Size(max = 50)
    @NotNull
    @Column(name = "UserID", nullable = false, length = 50)
    private String userID;

    @Size(max = 255)
    @Nationalized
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