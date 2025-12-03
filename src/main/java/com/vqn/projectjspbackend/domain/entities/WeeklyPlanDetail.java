package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "WeeklyPlanDetails", schema = "dbo")
public class WeeklyPlanDetail {
    @Id
    @UuidGenerator
    @Column(name = "PlanDetailID", nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "PlanID")
    private WeeklyPlan planID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DayID")
    private Day dayID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ProductID")
    private Product productID;

    @Nationalized
    @Lob
    @Column(name = "MealType")
    private String mealType;

}