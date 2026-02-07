package com.eduplatlearn.api.controller;

import com.eduplatlearn.domain.Cours;
import com.eduplatlearn.dto.CoursView;
import com.eduplatlearn.service.CoursService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cours")
public class CoursController {

    private final CoursService coursService;

    public CoursController(CoursService coursService) {
        this.coursService = coursService;
    }

    @GetMapping
    public List<CoursView> getAllCours() {
        return coursService.getAllCours();
    }
}
