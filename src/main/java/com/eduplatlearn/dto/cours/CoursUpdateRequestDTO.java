package com.eduplatlearn.dto.cours;

public record CoursUpdateRequestDTO(
        String titre,
        String description,
        String niveau,
        Boolean publie
) {}