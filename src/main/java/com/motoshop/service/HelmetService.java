package com.motoshop.service;

import com.motoshop.model.Helmet;
import com.motoshop.repository.HelmetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HelmetService {
    @Autowired
    private HelmetRepository helmetRepository;

    public List<Helmet> getAllHelmets() {
        return helmetRepository.findAll();
    }

    public Helmet getHelmetById(Integer id) {
        return helmetRepository.findById(id).orElse(null);
    }
} 