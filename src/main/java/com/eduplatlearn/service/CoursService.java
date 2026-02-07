package com.eduplatlearn.service;

import com.eduplatlearn.dto.CoursView;

import java.util.List;

public interface CoursService {
    List<CoursView> getAllCours();
    CoursView getById(Long id);
    CoursView create(CoursRequest request);
    CoursView update(Long id, CoursRequest request);
    void delete(Long id);
}