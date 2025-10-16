package com.motoshop.controller;

import com.motoshop.model.Balaclava;
import com.motoshop.service.BalaclavaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/balaclavas")
@CrossOrigin(origins = "*")
public class BalaclavaController {
    @Autowired
    private BalaclavaService balaclavaService;

    @GetMapping
    public ResponseEntity<List<Balaclava>> getAllBalaclavas() {
        try {
            List<Balaclava> balaclavas = balaclavaService.getAllBalaclavas();
            return ResponseEntity.ok(balaclavas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getBalaclavaImage(@PathVariable Integer id) {
        try {
            var balaclavaOpt = balaclavaService.getBalaclavaById(id);
            if (balaclavaOpt.isPresent()) {
                Balaclava balaclava = balaclavaOpt.get();
                byte[] imageBytes = balaclava.getImage();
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