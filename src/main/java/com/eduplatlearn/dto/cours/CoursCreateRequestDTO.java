package com.eduplatlearn.dto;

public record CoursCreateRequestDTO(
        String titre,
        String description,
        String niveau,
        Boolean publie
) {}