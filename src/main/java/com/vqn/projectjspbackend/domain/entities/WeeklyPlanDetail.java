package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UuidGenerator;

@Getter
@Setter
@Entity
@Table(name = "WeeklyPlanDetails", schema = "dbo")
public class WeeklyPlanDetail {
    @Id
    @Size(max = 50)
    @Column(name = "PlanDetailID", nullable = false, length = 50)
    @UuidGenerator
    private String planDetailID;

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

    @Size(max = 50)
    @Nationalized
    @Column(name = "MealType", length = 50)
    private String mealType;

}