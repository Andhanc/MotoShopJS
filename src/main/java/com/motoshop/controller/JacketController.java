package com.motoshop.controller;

import com.motoshop.model.Jacket;
import com.motoshop.service.JacketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jackets")
public class JacketController {
    @Autowired
    private JacketService jacketService;

    @GetMapping
    public ResponseEntity<List<Jacket>> getAllJackets() {
        try {
            List<Jacket> jackets = jacketService.getAllJackets();
            return ResponseEntity.ok(jackets);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getJacketImage(@PathVariable Integer id) {
        try {
            Jacket jacket = jacketService.getJacketById(id).orElse(null);
            if (jacket != null && jacket.getImage() != null) {
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.IMAGE_JPEG);
                return ResponseEntity.ok()
                        .headers(headers)
                        .body(jacket.getImage());
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
} 