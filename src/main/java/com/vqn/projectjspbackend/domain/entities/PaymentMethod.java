package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "PaymentMethod", schema = "dbo")
public class PaymentMethod {
    @Id
    @UuidGenerator
    @Column(name = "PaymentID", nullable = false)
    private UUID id;

    @NotNull
    @Nationalized
    @Lob
    @Column(name = "PaymentName", nullable = false)
    private String paymentName;

}