package com.motoshop.service;

import com.motoshop.model.Trouser;
import com.motoshop.repository.TrouserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TrouserService {
    @Autowired
    private TrouserRepository trouserRepository;

    @Transactional(readOnly = true)
    public List<Trouser> getAllTrousers() {
        return trouserRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    @Transactional(readOnly = true)
    public Optional<Trouser> getTrouserById(Integer id) {
        return trouserRepository.findById(id);
    }
} 