package com.motoshop.repository;

import com.motoshop.model.Overall;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OverallRepository extends JpaRepository<Overall, Integer> {
} 