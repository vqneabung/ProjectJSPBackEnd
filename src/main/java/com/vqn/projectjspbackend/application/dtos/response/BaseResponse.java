package com.vqn.projectjspbackend.application.dtos.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BaseResponse<T> {

    @JsonProperty("success")
    public boolean Success;

    @JsonProperty("message")
    public String Message;

    @JsonProperty("data")
    public T Data;

}

