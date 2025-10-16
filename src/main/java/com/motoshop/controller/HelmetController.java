package com.motoshop.controller;

import com.motoshop.model.Helmet;
import com.motoshop.service.HelmetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/helmets")
public class HelmetController {
    @Autowired
    private HelmetService helmetService;

    @GetMapping
    public ResponseEntity<List<Helmet>> getAllHelmets() {
        try {
            List<Helmet> helmets = helmetService.getAllHelmets();
            return ResponseEntity.ok(helmets);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getHelmetImage(@PathVariable Integer id) {
        try {
            Helmet helmet = helmetService.getHelmetById(id);
            if (helmet != null && helmet.getImage() != null) {
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.IMAGE_JPEG);
                return ResponseEntity.ok()
                        .headers(headers)
                        .body(helmet.getImage());
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
} 