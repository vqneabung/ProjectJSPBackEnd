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
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "Orders", schema = "dbo")
public class Order {
    @Id
    @UuidGenerator
    @Column(name = "OrderID", nullable = false)
    private UUID id;

    @Size(max = 50)
    @NotNull
    @Column(name = "UserID", nullable = false, length = 50)
    private String userID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PaymentID")
    private PaymentMethod paymentID;

    @Column(name = "TotalPrice", precision = 18)
    private BigDecimal totalPrice;

    @ColumnDefault("getdate()")
    @Column(name = "OrderDate")
    private Instant orderDate;

    @Column(name = "OrderStatus")
    private Integer orderStatus;

    @Nationalized
    @Lob
    @Column(name = "ShippingAddress")
    private String shippingAddress;

}