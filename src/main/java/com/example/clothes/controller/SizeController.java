package com.example.clothes.controller;

import com.example.clothes.model.Admin;
import com.example.clothes.model.Size;
import com.example.clothes.service.AdminService;
import com.example.clothes.service.SizeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/size")
public class SizeController {

    private final SizeService sizeService;

    public SizeController(SizeService sizeService) {
        this.sizeService = sizeService;
    }

    @GetMapping
    public List<Size> getAllSize() {
        return sizeService.findAll();
    }

    // POST create a new admin
    @PostMapping
    public Size createSize(@RequestBody Size size) {
        return sizeService.save(size);
    }

    // DELETE an admin
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable Integer id) {
        return sizeService.deleteById(id);
    }
}

