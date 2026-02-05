package com.eduplatlearn.infrastructure.runner;

import com.eduplatlearn.domain.Cours;
import com.eduplatlearn.repository.CoursRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Transactional
public class JpaExecutionAnalysisRunner implements CommandLineRunner {

    private final CoursRepository coursRepository;

    public JpaExecutionAnalysisRunner(CoursRepository coursRepository) {
        this.coursRepository = coursRepository;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== SLIDE 3 - CREATE THEN READ ===");

        // CREATE
        Cours newCours = new Cours();
        newCours.setTitre("Cours Démo - Persistence Context");
        newCours.setDescription("Insertion pour démarrer le CRUD (Slide 3)");
        newCours.setNiveau("Master 1");
        newCours.setPublie(true);

        Cours saved = coursRepository.save(newCours);
        Long id = saved.getId();

        System.out.println("ID généré = " + id);

        // READ ALL
        List<Cours> cours = coursRepository.findAll();

        cours.forEach(c -> {
            System.out.println("Cours : " + c.getTitre());
            // MANY-TO-MANY (enseignants)
            System.out.println("Nb enseignants: " + c.getEnseignants().size());
            // ONE-TO-MANY (modules)
            System.out.println("Nb modules: " + c.getModules().size());
        });
        // FIND

        Cours c1 = coursRepository.findById(id).orElseThrow();
        Cours c2 = coursRepository.findById(id).orElseThrow();
        System.out.println("Même instance Java (c1 == c2) ? " + (c1 == c2));

        System.out.println("=== END  ===");
    }
}
