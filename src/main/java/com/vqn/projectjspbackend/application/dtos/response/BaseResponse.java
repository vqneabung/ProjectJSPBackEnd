package com.vqn.projectjspbackend.application.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BaseResponse<T> {

    public boolean Success;

    public String Message;

    public T Data;

}

