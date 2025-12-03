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
@Table(name = "Recipes", schema = "dbo")
public class Recipe {
    @Id
    @UuidGenerator
    @Column(name = "RecipeID", nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "ProductID")
    private Product productID;

    @Nationalized
    @Lob
    @Column(name = "Instruction")
    private String instruction;

    @Nationalized
    @Lob
    @Column(name = "IngredientsSummary")
    private String ingredientsSummary;

}