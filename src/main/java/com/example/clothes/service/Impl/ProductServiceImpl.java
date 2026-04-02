package com.example.clothes.service.Impl;

import com.example.clothes.model.Product;
import com.example.clothes.repository.ProductRepository;
import com.example.clothes.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> findById(Integer id) {
        return productRepository.findById(id);
    }

    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }


    @Override
    public ResponseEntity<Void> deleteById(Integer id) {
        productRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
