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
@Table(name = "PaymentMethod", schema = "dbo")
public class PaymentMethod {
    @Id
    @Size(max = 20)
    @Column(name = "PaymentID", nullable = false, length = 20)
    @UuidGenerator
    private String paymentID;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "PaymentName", nullable = false, length = 50)
    private String paymentName;

}