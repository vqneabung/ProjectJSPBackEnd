package com.vqn.projectjspbackend.application.dtos.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.Nationalized;

@Data
public class CategoryRequest {

    @Size(max = 255)
    @NotNull
    @Nationalized
    @JsonProperty("categoryName")
    private String categoryName;

    @Size(max = 255)
    @Nationalized
    private String description;

}
