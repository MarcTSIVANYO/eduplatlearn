package com.eduplatlearn.repository;
import com.eduplatlearn.domain.Cours;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoursRepository extends JpaRepository<Cours, Long> {
}
