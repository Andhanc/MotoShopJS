package com.motoshop.controller;

import com.motoshop.model.Trouser;
import com.motoshop.service.TrouserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trousers")
@CrossOrigin(origins = "*")
public class TrouserController {
    @Autowired
    private TrouserService trouserService;

    @GetMapping
    public ResponseEntity<List<Trouser>> getAllTrousers() {
        try {
            List<Trouser> trousers = trouserService.getAllTrousers();
            return ResponseEntity.ok(trousers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getTrouserImage(@PathVariable Integer id) {
        try {
            var trouserOpt = trouserService.getTrouserById(id);
            if (trouserOpt.isPresent()) {
                Trouser trouser = trouserOpt.get();
                byte[] imageBytes = trouser.getImage();
                if (imageBytes != null) {
                    HttpHeaders headers = new HttpHeaders();
                    headers.setContentType(MediaType.IMAGE_JPEG);
                    return new ResponseEntity<>(imageBytes, headers, HttpStatus.OK);
                }
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
} 