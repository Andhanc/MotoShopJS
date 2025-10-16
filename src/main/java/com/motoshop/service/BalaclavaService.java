package com.motoshop.service;

import com.motoshop.model.Balaclava;
import com.motoshop.repository.BalaclavaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BalaclavaService {
    @Autowired
    private BalaclavaRepository balaclavaRepository;

    @Transactional(readOnly = true)
    public List<Balaclava> getAllBalaclavas() {
        return balaclavaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Balaclava> getBalaclavaById(Integer id) {
        return balaclavaRepository.findById(id);
    }
} 