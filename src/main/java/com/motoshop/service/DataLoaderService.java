package com.motoshop.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.motoshop.model.*;
import com.motoshop.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

// @Service
public class DataLoaderService {
    @Autowired
    private ShoeRepository shoeRepository;
    @Autowired
    private TrouserRepository trouserRepository;
    @Autowired
    private JacketRepository jacketRepository;
    @Autowired
    private GloveRepository gloveRepository;
    @Autowired
    private BalaclavaRepository balaclavaRepository;
    @Autowired
    private HelmetRepository helmetRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostConstruct
    public void loadData() {
        try {
            loadShoes();
            loadTrousers();
            loadJackets();
            loadGloves();
            loadBalaclavas();
            loadHelmets();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadShoes() throws IOException {
        ClassPathResource resource = new ClassPathResource("json/shoes.json");
        List<Shoe> shoes = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Shoe[].class));
        ClassPathResource imageResource = new ClassPathResource("static/img/shoes.jpg");
        byte[] imageBytes = imageResource.getInputStream().readAllBytes();
        for (Shoe shoe : shoes) {
            shoe.setImage(imageBytes);
            shoeRepository.save(shoe);
        }
    }

    private void loadTrousers() throws IOException {
        ClassPathResource resource = new ClassPathResource("json/trousers.json");
        List<Trouser> trousers = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Trouser[].class));
        ClassPathResource imageResource = new ClassPathResource("static/img/trousers.jpg");
        byte[] imageBytes = imageResource.getInputStream().readAllBytes();
        for (Trouser trouser : trousers) {
            trouser.setImage(imageBytes);
            trouserRepository.save(trouser);
        }
    }

    private void loadJackets() throws IOException {
        ClassPathResource resource = new ClassPathResource("json/jackets.json");
        List<Jacket> jackets = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Jacket[].class));
        ClassPathResource imageResource = new ClassPathResource("static/img/jacket.jpg");
        byte[] imageBytes = imageResource.getInputStream().readAllBytes();
        for (Jacket jacket : jackets) {
            jacket.setImage(imageBytes);
            jacketRepository.save(jacket);
        }
    }

    private void loadGloves() throws IOException {
        ClassPathResource resource = new ClassPathResource("json/gloves.json");
        List<Glove> gloves = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Glove[].class));
        ClassPathResource imageResource = new ClassPathResource("static/img/gloves.png");
        byte[] imageBytes = imageResource.getInputStream().readAllBytes();
        for (Glove glove : gloves) {
            glove.setImage(imageBytes);
            gloveRepository.save(glove);
        }
    }

    private void loadBalaclavas() throws IOException {
        ClassPathResource resource = new ClassPathResource("json/balaclavas.json");
        List<Balaclava> balaclavas = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Balaclava[].class));
        ClassPathResource imageResource = new ClassPathResource("static/img/balaclavas.jpg");
        byte[] imageBytes = imageResource.getInputStream().readAllBytes();
        for (Balaclava balaclava : balaclavas) {
            balaclava.setImage(imageBytes);
            balaclavaRepository.save(balaclava);
        }
    }

    private void loadHelmets() throws IOException {
        ClassPathResource resource = new ClassPathResource("json/helmets.json");
        List<Helmet> helmets = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Helmet[].class));
        ClassPathResource imageResource = new ClassPathResource("static/img/helmet.jpg");
        byte[] imageBytes = imageResource.getInputStream().readAllBytes();
        for (Helmet helmet : helmets) {
            helmet.setImage(imageBytes);
            helmetRepository.save(helmet);
        }
    }
} 