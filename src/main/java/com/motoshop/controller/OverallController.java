package com.motoshop.controller;

import com.motoshop.model.Overall;
import com.motoshop.service.OverallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/overalls")
@CrossOrigin(origins = "*")
public class OverallController {
    @Autowired
    private OverallService overallService;

    @GetMapping
    public ResponseEntity<List<Overall>> getAllOveralls() {
        try {
            List<Overall> overalls = overallService.getAllOveralls();
            return ResponseEntity.ok(overalls);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getOverallImage(@PathVariable Integer id) {
        try {
            var overallOpt = overallService.getOverallById(id);
            if (overallOpt.isPresent()) {
                Overall overall = overallOpt.get();
                byte[] imageBytes = overall.getImage();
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