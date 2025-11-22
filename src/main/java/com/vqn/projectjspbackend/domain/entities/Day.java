package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.UuidGenerator;

@Getter
@Setter
@Entity
@Table(name = "Days", schema = "dbo")
public class Day {
    @Id
    @Size(max = 10)
    @Column(name = "DayID", nullable = false, length = 10)
    @UuidGenerator
    private String dayID;

    @Size(max = 20)
    @Nationalized
    @Column(name = "DayName", length = 20)
    private String dayName;

}