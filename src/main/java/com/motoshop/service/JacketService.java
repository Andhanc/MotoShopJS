package com.motoshop.service;

import com.motoshop.model.Jacket;
import com.motoshop.repository.JacketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class JacketService {
    @Autowired
    private JacketRepository jacketRepository;

    @Transactional(readOnly = true)
    public List<Jacket> getAllJackets() {
        return jacketRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    @Transactional(readOnly = true)
    public Optional<Jacket> getJacketById(Integer id) {
        return jacketRepository.findById(id);
    }
} 