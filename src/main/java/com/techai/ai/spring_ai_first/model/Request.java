package com.techai.ai.spring_ai_first.model;

import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Data
public class Request {
    @Valid
    @NotNull
    private String prompt;
}
