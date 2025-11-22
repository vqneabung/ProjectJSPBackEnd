package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Entity
@Table(name = "UserPlanDetails", schema = "dbo")
public class UserPlanDetail {
    @Id
    @Size(max = 50)
    @Column(name = "UserPlanDetailID", nullable = false, length = 50)
    private String userPlanDetailID;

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

    @Size(max = 50)
    @Nationalized
    @Column(name = "MealType", length = 50)
    private String mealType;

    @ColumnDefault("0")
    @Column(name = "IsEaten")
    private Boolean isEaten;

}