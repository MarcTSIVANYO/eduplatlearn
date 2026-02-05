package com.eduplatlearn.infrastructure.runner;

import com.eduplatlearn.domain.Cours;
import com.eduplatlearn.repository.CoursRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JpaExecutionAnalysisRunner implements CommandLineRunner {

    private final CoursRepository coursRepository;

    public JpaExecutionAnalysisRunner(CoursRepository coursRepository) {
        this.coursRepository = coursRepository;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== JPA EXECUTION ANALYSIS ===");

        List<Cours> cours = coursRepository.findAll();

        cours.forEach(c -> {
            System.out.println("Cours : " + c.getTitre());

            // MANY-TO-MANY (enseignants)
            System.out.println("Nb enseignants: " + c.getEnseignants().size());

            // ONE-TO-MANY (modules)
            System.out.println("Nb modules: " + c.getModules().size());
        });

        System.out.println("=== END ANALYSIS ===");
    }
}
