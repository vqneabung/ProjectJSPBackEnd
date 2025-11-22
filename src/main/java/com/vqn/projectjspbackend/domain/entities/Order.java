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

@Getter
@Setter
@Entity
@Table(name = "Orders", schema = "dbo")
public class Order {
    @Id
    @Size(max = 50)
    @Column(name = "OrderID", nullable = false, length = 50)
    @UuidGenerator
    private String orderID;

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

    @Size(max = 300)
    @Nationalized
    @Column(name = "ShippingAddress", length = 300)
    private String shippingAddress;

}