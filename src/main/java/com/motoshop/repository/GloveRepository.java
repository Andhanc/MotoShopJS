package com.motoshop.repository;

import com.motoshop.model.Glove;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GloveRepository extends JpaRepository<Glove, Integer> {
} 