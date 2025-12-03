package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.*;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "UserPlanDetails", schema = "dbo")
public class UserPlanDetail {
    @Id
    @UuidGenerator
    @Column(name = "UserPlanDetailID", nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "UserPlanID")
    private UserPersonalPlan userPlanID;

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

    @ColumnDefault("0")
    @Column(name = "IsEaten")
    private Boolean isEaten;

}