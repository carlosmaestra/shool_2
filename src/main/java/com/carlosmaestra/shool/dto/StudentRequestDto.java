package com.carlosmaestra.shool.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StudentRequestDto(
        @NotBlank String name,
        @NotNull Long schoolId
) {}
