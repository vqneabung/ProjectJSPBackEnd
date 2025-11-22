package com.vqn.projectjspbackend.application.dtos.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.Nationalized;

public class CategoryRequest {

    @Size(max = 100)
    @NotNull
    @Nationalized
    public String categoryName;

    @Size(max = 255)
    @Nationalized
    public String description;

}
