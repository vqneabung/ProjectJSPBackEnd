package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "Products", schema = "dbo")
public class Product {
    @Id
    @Size(max = 20)
    @Column(name = "ProductID", nullable = false, length = 20)
    @UuidGenerator
    private String productID;

    @Size(max = 100)
    @NotNull
    @Nationalized
    @Column(name = "ProductName", nullable = false, length = 100)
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