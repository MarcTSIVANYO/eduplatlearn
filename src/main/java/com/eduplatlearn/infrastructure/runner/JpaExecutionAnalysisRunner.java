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
    @Transactional
    public void run(String... args) {

        // Décommenter uniquement la méthode du slide que vous exécutez en cours.
        // slide3_persistenceContext_createThenRead();
        // slide4_lazyLoading_inTx();
        //slide5_nPlusOne_demo();
        slide6_optimisations_joinFetch();
    }

    /**
     * SLIDE 3 – PERSISTENCE CONTEXT (CRUD: CREATE PUIS READ)
     * - CREATE : insertion d'un Cours (avec niveau obligatoire)
     * - READ : 2 lectures du même ID pour illustrer le cache L1 (identité)
     * - UPDATE : modification sans save() pour illustrer le dirty checking
     */
    private void slide3_persistenceContext_createThenRead() {
        System.out.println("=== SLIDE 3 - PERSISTENCE CONTEXT (CREATE THEN READ) ===");
        // CREATE : on insère un cours avec le champ `niveau` obligatoire
        Cours cours = new Cours();
        cours.setTitre("Cours Démo - Persistence Context");
        cours.setDescription("Démonstration CRUD + cache L1");
        cours.setNiveau("M1");
        cours.setPublie(false);
        Cours saved = coursRepository.save(cours);
        Long id = saved.getId();
        System.out.println("Cours inséré - ID = " + id);
        // READ : même ID relu 2 fois
        Cours c1 = coursRepository.findById(id).orElseThrow();
        Cours c2 = coursRepository.findById(id).orElseThrow();
        // Cache L1 (persistence context) : même instance Java dans la même transaction
        System.out.println("Même instance Java (c1 == c2) ? " + (c1 == c2));
        // UPDATE : dirty checking (sans save())
        c1.setTitre(c1.getTitre() + " (modifié)");
        System.out.println("Titre modifié sans save() -> UPDATE au flush/commit.");
        System.out.println("=== END SLIDE 3 ===");
    }

    /**
     * SLIDE 4 – LAZY LOADING (DANS TRANSACTION)
     * Pré-requis : au moins 1 cours avec au moins 1 module associé.
     * But : montrer que l'accès à une relation LAZY déclenche une requête SQL secondaire.
     */
    private void slide4_lazyLoading_inTx() {
        System.out.println("=== SLIDE 4 - LAZY LOADING (IN TX) ===");
        // Assure un dataset minimal : 1 cours + 1 module
        Cours cours = ensureCoursWithAtLeastOneModule();
        // READ principal : chargement du cours (1 SELECT)
        System.out.println("Cours: " + cours.getTitre());
        // LAZY : premier accès -> déclenche SELECT sur module (requête secondaire)
        System.out.println("Nb modules (déclenche lazy): " + cours.getModules().size());
        System.out.println("=== END SLIDE 4 ===");
    }

    /**
     * SLIDE 5 – PROBLÈME N+1
     * But :
     * - Préparer un dataset "piège" : 3 cours, chacun 2 modules
     * - Provoquer le N+1 : findAll() puis boucle + accès LAZY à modules
     */
    private void slide5_nPlusOne_demo() {
        /*
         * ============================================================
         * PRÉPARATION DU DATASET POUR SLIDE 5
         *  - 3 Cours (niveau non null)
         *  - chaque Cours → 2 Modules
         * ============================================================
         */
        moduleRepository.deleteAll();
        coursRepository.deleteAll();
        for (int i = 1; i <= 3; i++) {
            Cours cours = new Cours();
            cours.setTitre("Cours " + i);
            cours.setDescription("Cours démo N+1 - " + i);
            cours.setNiveau("M1");
            cours.setPublie(false);
            coursRepository.save(cours);
            for (int j = 1; j <= 2; j++) {
                Module module = new Module();
                module.setTitre("Module " + j + " du Cours " + i);
                module.setDescription("Module démo pour N+1");
                module.setOrdre(j);
                // Côté propriétaire : la FK est dans Module
                module.setCours(cours);
                // Cohérence objet : maintient la collection côté Cours
                cours.getModules().add(module);
                moduleRepository.save(module);
            }
        }

        /*
         * ============================================================
         * DÉMONSTRATION N+1
         *  - 1 SELECT sur cours
         *  - N SELECT sur module (1 par cours) lors du getModules().size()
         * ============================================================
         */
        System.out.println("=== SLIDE 5 - N+1 DEMO ===");
        List<Cours> coursList = coursRepository.findAll();
        for (Cours c : coursList) {
            System.out.println("Cours: " + c.getTitre());
            System.out.println("Nb modules: " + c.getModules().size());
        }
        System.out.println("=== END N+1 DEMO ===");
    }

    /**
     * SLIDE 6 – OPTIMISATIONS (ÉVITER N+1)
     * Approche : utiliser un fetch join (JPQL) OU un EntityGraph.
     * Ici, on suppose que tu ajoutes une méthode dédiée dans le repository.
     *
     * A) JPQL FETCH JOIN (recommandé pour la démo)
     *    @Query("select distinct c from Cours c left join fetch c.modules")
     *    List<Cours> findAllWithModules();
     *
     * B) EntityGraph (alternative)
     *    @EntityGraph(attributePaths = {"modules"})
     *    List<Cours> findAll();
     */
    private void slide6_optimisations_joinFetch() {
        System.out.println("=== SLIDE 6 - OPTIMISATION (JOIN FETCH) ===");
        // Pré-requis : dataset identique à slide 5
        if (coursRepository.count() < 3) {
            System.out.println("Dataset insuffisant : exécuter d’abord slide5_nPlusOne_demo() une fois.");
            return;
        }
        // IMPORTANT : cette méthode doit exister dans ton repository (à créer)
        List<Cours> coursList = coursRepository.findAllWithModules();
        // Ici, l'accès à modules ne doit pas déclencher N requêtes supplémentaires
        for (Cours c : coursList) {
            System.out.println("Cours: " + c.getTitre());
            System.out.println("Nb modules (sans N+1): " + c.getModules().size());
        }
        System.out.println("=== END SLIDE 6 ===");
    }

    /**
     * Helper pédagogique : garantit un cours avec au moins 1 module,
     * en respectant la contrainte `niveau` non null.
     */
    private Cours ensureCoursWithAtLeastOneModule() {
        // On prend un cours existant si possible
        Cours cours = coursRepository.findAll().stream().findFirst().orElse(null);
        // S'il n'y en a pas, on en crée un (avec niveau obligatoire)
        if (cours == null) {
            Cours newCours = new Cours();
            newCours.setTitre("Cours Démo - Lazy Loading");
            newCours.setDescription("Cours créé pour démonstration lazy");
            newCours.setPublie(false);
            newCours.setNiveau("M1"); // IMPORTANT
            cours = coursRepository.save(newCours);
        }
        // Si aucun module associé, on en crée un
        if (cours.getModules() == null || cours.getModules().isEmpty()) {
            Module module = new Module();
            module.setTitre("Module Démo - Lazy Loading");
            module.setDescription("Module créé pour démonstration lazy");
            module.setCours(cours);
            cours.getModules().add(module);
            moduleRepository.save(module);
        }
        return cours;
    }
}
