package com.carlosmaestra.shool.dto;

public record StudentResponseDto(
        Long id,
        String name,
        Long schoolId,
        String schoolName
) {}
