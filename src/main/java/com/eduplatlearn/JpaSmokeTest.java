package com.eduplatlearn;

import com.eduplatlearn.domain.*;
import com.eduplatlearn.domain.Module;
import com.eduplatlearn.repository.*;
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class JpaSmokeTest {

    @Autowired EnseignantRepository enseignantRepository;
    @Autowired CoursRepository coursRepository;
    @Autowired ModuleRepository moduleRepository;
    @Autowired LeconRepository leconRepository;
    @Autowired RessourceRepository ressourceRepository;

    @Test
    void should_persist_graph_and_joined_inheritance() {
        // 1) Créer Cours
        Cours cours = new Cours("JPA Avancé", "ORM, relations, héritage", "MASTER");
        cours = coursRepository.save(cours);
        assertThat(cours.getId()).isNotNull();

        // 2) Créer Module rattaché au cours (côté propriétaire = Module)
        Module module = new Module("Mapping", "Relations 1-N", 1);
        // IMPORTANT : ici il faut un moyen de lier module -> cours.
        // Si tu n'as pas encore ajouté de méthode métier, tu peux temporairement utiliser un setter package-private
        // ou ajouter une méthode dédiée (recommandé) : module.attacherAuCours(cours)
        // Exemple si champ 'cours' existe :
        // module.attacherAuCours(cours);
        //
        // Pour rester cohérent avec le choix "pas de setters publics", on recommande une méthode métier.
    }
}
