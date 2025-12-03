package com.vqn.projectjspbackend.domain.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "Days", schema = "dbo")
public class Day {
    @Id
    @UuidGenerator
    @Column(name = "DayID", nullable = false)
    private UUID id;

    @Nationalized
    @Lob
    @Column(name = "DayName")
    private String dayName;

}