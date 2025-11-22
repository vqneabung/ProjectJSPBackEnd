package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.UuidGenerator;

@Getter
@Setter
@Entity
@Table(name = "Categories", schema = "dbo")
public class Category {
    @Id
    @Size(max = 20)
    @Column(name = "CategoryID", nullable = false, length = 20)
    @UuidGenerator
    private String categoryID;

    @Size(max = 100)
    @NotNull
    @Nationalized
    @Column(name = "CategoryName", nullable = false, length = 100)
    private String categoryName;

    @Size(max = 255)
    @Nationalized
    @Column(name = "Description")
    private String description;

}