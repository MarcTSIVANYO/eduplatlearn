package com.eduplatlearn.service.impl;

import com.eduplatlearn.domain.Cours;
import com.eduplatlearn.dto.CoursRequest;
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
    public List<CoursView> getAll() {
        return coursRepository.findAll().stream().map(this::toView).toList();
    }

    @Override
    public CoursView getById(Long id) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cours not found: " + id));
        return toView(cours);
    }

    @Override
    public CoursView create(CoursRequest request) {
        Cours cours = new Cours();
        cours.setTitre(request.titre());
        cours.setDescription(request.description());
        cours.setNiveau(request.niveau());
        cours.setPublie(request.publie());
        return toView(coursRepository.save(cours));
    }

    @Override
    public CoursView update(Long id, CoursRequest request) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cours not found: " + id));
        cours.setTitre(request.titre());
        return toView(coursRepository.save(cours));
    }

    @Override
    public void delete(Long id) {
        if (!coursRepository.existsById(id)) {
            throw new IllegalArgumentException("Cours not found: " + id);
        }
        coursRepository.deleteById(id);
    }

    private CoursView toView(Cours cours) {
        return new CoursView(cours.getId(), cours.getTitre(), cours.getDescription(),cours.getNiveau(), cours.getPublie());
    }
}


