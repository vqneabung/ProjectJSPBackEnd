package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "ProductInventory", schema = "dbo")
public class ProductInventory {
    @Id
    @UuidGenerator
    @Column(name = "InventoryID", nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "ProductID")
    private Product productID;

    @NotNull
    @Column(name = "StockDate", nullable = false)
    private LocalDate stockDate;

    @ColumnDefault("0")
    @Column(name = "SoldQuantity")
    private Integer soldQuantity;

    @ColumnDefault("0")
    @Column(name = "ReservedQuantity")
    private Integer reservedQuantity;

    @ColumnDefault("0")
    @Column(name = "IsClosed")
    private Boolean isClosed;

}