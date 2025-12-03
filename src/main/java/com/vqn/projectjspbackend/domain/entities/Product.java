package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "Products", schema = "dbo")
public class Product {
    @Id
    @UuidGenerator
    @Column(name = "ProductID", nullable = false)
    private UUID id;

    @NotNull
    @Nationalized
    @Lob
    @Column(name = "ProductName", nullable = false)
    private String productName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CategoryID")
    private Category categoryID;

    @Column(name = "ProductPrice", precision = 18)
    private BigDecimal productPrice;

    @ColumnDefault("1")
    @Column(name = "IsActive")
    private Boolean isActive;

}