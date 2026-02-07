package com.eduplatlearn.infrastructure.runner;

import com.eduplatlearn.domain.Cours;
import com.eduplatlearn.domain.Module;
import com.eduplatlearn.repository.CoursRepository;
import com.eduplatlearn.repository.ModuleRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Transactional
public class JpaExecutionAnalysisRunner implements CommandLineRunner {

    private final CoursRepository coursRepository;
    private  final  ModuleRepository moduleRepository;

    public JpaExecutionAnalysisRunner(CoursRepository coursRepository, ModuleRepository moduleRepository) {
        this.coursRepository = coursRepository;
        this.moduleRepository = moduleRepository;
    }

    @Override
    public void run(String... args) {
   /*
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
*/
      /*  //P4 : Créer un module
        Cours coursS4= coursRepository.findById(1L).orElseThrow();
        System.out.println("Cours: " + coursS4.getTitre());
        Module module = new  Module();
        module.setTitre("Module Démo - Lazy Loading");
        module.setDescription("Module créé pour démonstration du lazy loading");
        module.setOrdre(1);
        //ASSOCIATION AVEC LE COURS
        module.setCours(coursS4);
        // Cohérence côté objet
        coursS4.getModules().add(module);
        // Persistance
        moduleRepository.save(module);
        System.out.println("=== SLIDE 4 - LAZY LOADING (IN TX) ===");
        // Déclenchement lazy : 1er accès à la relation
        System.out.println("Nb modules: " + coursS4.getModules().size());
        System.out.println("=== END SLIDE 4 ===");*/

        // P5
        // Nettoyage optionnel pour une démo propre
        moduleRepository.deleteAll();
        coursRepository.deleteAll();

        for (int i = 1; i <= 3; i++) {

            Cours cours = new Cours();
            cours.setTitre("Cours " + i);
            cours.setDescription("Cours démo N+1 - " + i);
            cours.setNiveau("Master 1");
            cours.setPublie(true);

            coursRepository.save(cours);

            for (int j = 1; j <= 2; j++) {
                Module module = new Module();
                module.setTitre("Module " + j + " du Cours " + i);
                module.setDescription("Module démo N+1");
                module.setOrdre(1);
                module.setCours(cours);              // côté propriétaire
                cours.getModules().add(module);      // cohérence objet

                moduleRepository.save(module);
            }
        }

        System.out.println("=== SLIDE 5 - N+1 DEMO ===");
        List<Cours> coursS5 = coursRepository.findAll();
        for (Cours c : coursS5) {
            System.out.println("Cours: " + c.getTitre());
            System.out.println("Nb modules: " + c.getModules().size());
        }

        System.out.println("=== END N+1 DEMO ===");
        System.out.println("=== END  ===");
    }
}
