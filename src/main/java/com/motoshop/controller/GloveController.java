package com.motoshop.controller;

import com.motoshop.model.Glove;
import com.motoshop.service.GloveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gloves")
@CrossOrigin(origins = "*")
public class GloveController {
    @Autowired
    private GloveService gloveService;

    @GetMapping
    public ResponseEntity<List<Glove>> getAllGloves() {
        try {
            List<Glove> gloves = gloveService.getAllGloves();
            return ResponseEntity.ok(gloves);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getGloveImage(@PathVariable Integer id) {
        try {
            var gloveOpt = gloveService.getGloveById(id);
            if (gloveOpt.isPresent()) {
                Glove glove = gloveOpt.get();
                byte[] imageBytes = glove.getImage();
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