package com.motoshop.controller;

import com.motoshop.model.Shoe;
import com.motoshop.service.ShoeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shoes")
@CrossOrigin(origins = "*")
public class ShoeController {
    @Autowired
    private ShoeService shoeService;

    @GetMapping
    public ResponseEntity<List<Shoe>> getAllShoes() {
        try {
            List<Shoe> shoes = shoeService.getAllShoes();
            return ResponseEntity.ok(shoes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getShoeImage(@PathVariable Integer id) {
        try {
            var shoeOpt = shoeService.getShoeById(id);
            if (shoeOpt.isPresent()) {
                Shoe shoe = shoeOpt.get();
                byte[] imageBytes = shoe.getImage();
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