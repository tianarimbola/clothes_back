package com.example.clothes.controller;

import com.example.clothes.model.Admin;
import com.example.clothes.model.Product;
import com.example.clothes.service.AdminService;
import com.example.clothes.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping
    public List<Product> getAllAdmin() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Product> getAdminById(@PathVariable Integer id) {
        return productService.findById(id);
    }

    // POST create a new admin
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.save(product);
    }

    // DELETE an admin
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable Integer id) {
        return productService.deleteById(id);
    }
}

