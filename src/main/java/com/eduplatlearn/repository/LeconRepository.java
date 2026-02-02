package com.eduplatlearn.repository;

import com.eduplatlearn.domain.Lecon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeconRepository extends JpaRepository<Lecon, Long> {
}