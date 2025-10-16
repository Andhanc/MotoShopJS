package com.motoshop.service;

import com.motoshop.model.Overall;
import com.motoshop.repository.OverallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class OverallsService {
    @Autowired
    private OverallRepository overallRepository;

    @Transactional(readOnly = true)
    public List<Overall> getAllOveralls() {
        return overallRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    @Transactional(readOnly = true)
    public Optional<Overall> getOverallById(Integer id) {
        return overallRepository.findById(id);
    }
} 