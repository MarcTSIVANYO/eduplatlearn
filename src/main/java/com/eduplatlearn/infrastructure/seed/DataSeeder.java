package com.eduplatlearn.infrastructure.seed;

import com.eduplatlearn.domain.Cours;
import com.eduplatlearn.repository.CoursRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true")
public class DataSeeder implements CommandLineRunner {

    private final CoursRepository coursRepository;

    public DataSeeder(CoursRepository coursRepository) {
        this.coursRepository = coursRepository;
    }

    @Override
    public void run(String... args) {
        if (coursRepository.count() > 0) {
            return; // seed déjà fait
        }

        // Seed minimal: 1 cours suffit pour SLIDE 3
        Cours cours = new Cours();
        cours.setTitre("Cours Démo - Persistence Context");
        cours.setDescription("Données minimales pour démonstration SLIDE 3");
        cours.setNiveau("L1");
        cours.setPublie(false);

        coursRepository.save(cours);
    }
}
