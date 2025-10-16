package com.motoshop.repository;

import com.motoshop.model.Balaclava;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BalaclavaRepository extends JpaRepository<Balaclava, Integer> {
} 