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
@Table(name = "Recipes", schema = "dbo")
public class Recipe {
    @Id
    @Size(max = 20)
    @Column(name = "RecipeID", nullable = false, length = 20)
    @UuidGenerator
    private String recipeID;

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