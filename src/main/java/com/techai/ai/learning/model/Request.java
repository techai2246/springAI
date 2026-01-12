package com.techai.ai.learning.model;

import lombok.Data;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Data
public class Request {
    @Valid
    @NotNull
    private String prompt;
}
