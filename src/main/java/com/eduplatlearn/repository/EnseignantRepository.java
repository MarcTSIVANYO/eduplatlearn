package com.eduplatlearn.repository;
import com.eduplatlearn.domain.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {

}