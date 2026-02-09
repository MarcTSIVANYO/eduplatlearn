package com.eduplatlearn.dto.cours;

public record CoursCreateRequestDTO(
        String titre,
        String description,
        String niveau,
        Boolean publie
) {}