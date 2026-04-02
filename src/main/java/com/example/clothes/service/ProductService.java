package com.example.clothes.service;

import com.example.clothes.model.Product;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> findAll();
    Optional<Product> findById(Integer id) ;
    Product save(Product product) ;
    ResponseEntity<Void> deleteById(Integer id);
}
