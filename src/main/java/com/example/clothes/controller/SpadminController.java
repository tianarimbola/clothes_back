package com.example.clothes.controller;

import com.example.clothes.model.Spadmin;
import com.example.clothes.service.SpadminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/spadmin")
public class SpadminController {

    private final SpadminService spadminService;

    public SpadminController(SpadminService spadminService) {
        this.spadminService = spadminService;
    }
    @GetMapping
    public List<Spadmin> getAllAdmin() {
        return spadminService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Spadmin> getAdminById(@PathVariable Integer id) {
        return spadminService.findById(id);
    }

    // POST create a new admin
    @PostMapping
    public Spadmin createAdmin(@RequestBody Spadmin spadmin) {
        return spadminService.save(spadmin);
    }

    // DELETE an admin
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable Integer id) {
         return spadminService.deleteById(id);
        }
}

