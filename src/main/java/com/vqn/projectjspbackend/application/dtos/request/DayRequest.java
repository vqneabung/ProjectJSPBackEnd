package com.vqn.projectjspbackend.application.dtos.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import lombok.Data;
import org.hibernate.annotations.Nationalized;

@Data
public class DayRequest {

    @Nationalized
    @Lob
    @JsonProperty("dayName")
    private String dayName;

}
