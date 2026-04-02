package com.example.clothes.controller;

import com.example.clothes.model.Type;
import com.example.clothes.service.TypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/type")
public class TypeController {

    private final TypeService typeService;

    public TypeController(TypeService typeService) {
        this.typeService = typeService;
    }

    @GetMapping
    public List<Type> getAllType() {
        return typeService.findAll();
    }

    // POST create a new admin
    @PostMapping
    public Type createType(@RequestBody Type type) {
        return typeService.save(type);
    }

    // DELETE an admin
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable Integer id) {
        return typeService.deleteById(id);
    }
}

