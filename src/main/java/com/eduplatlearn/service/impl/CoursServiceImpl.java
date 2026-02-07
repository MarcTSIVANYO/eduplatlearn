package com.eduplatlearn.service.impl;

import com.eduplatlearn.domain.Cours;
import com.eduplatlearn.dto.CoursView;
import com.eduplatlearn.repository.CoursRepository;
import com.eduplatlearn.service.CoursService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursServiceImpl implements CoursService {

    private final CoursRepository coursRepository;

    public CoursServiceImpl(CoursRepository coursRepository) {
        this.coursRepository = coursRepository;
    }

    @Override
    public List<CoursView> getAllCours() {
        return coursRepository.findAll().stream().map(this::toView).toList();
    }
    private CoursView toView(Cours cours) {
        return new CoursView(cours.getId(), cours.getTitre(), cours.getDescription(),cours.getNiveau(), cours.getPublie());
    }
}
