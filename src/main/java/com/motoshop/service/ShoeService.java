package com.motoshop.service;

import com.motoshop.model.Shoe;
import com.motoshop.repository.ShoeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ShoeService {
    @Autowired
    private ShoeRepository shoeRepository;

    @Transactional(readOnly = true)
    public List<Shoe> getAllShoes() {
        return shoeRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    @Transactional(readOnly = true)
    public Optional<Shoe> getShoeById(Integer id) {
        return shoeRepository.findById(id);
    }
} 