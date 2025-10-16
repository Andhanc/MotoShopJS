package com.motoshop.service;

import com.motoshop.model.Glove;
import com.motoshop.repository.GloveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class GloveService {
    @Autowired
    private GloveRepository gloveRepository;

    @Transactional(readOnly = true)
    public List<Glove> getAllGloves() {
        return gloveRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Glove> getGloveById(Integer id) {
        return gloveRepository.findById(id);
    }
} 