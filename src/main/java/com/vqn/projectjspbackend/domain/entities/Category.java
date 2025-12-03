package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "Categories", schema = "dbo")
public class Category {
    @Id
    @NonNull
    @UuidGenerator
    @Column(name = "CategoryID", nullable = false)
    private UUID categoryID;

    @NotNull
    @Nationalized
    @Lob
    @Column(name = "CategoryName", nullable = false)
    private String categoryName;

    @Nationalized
    @Lob
    @Column(name = "Description")
    private String description;

}