package com.example.clothes.service;

import com.example.clothes.model.Size;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface SizeService {
    List<Size> findAll();
    Size save(Size size) ;
    ResponseEntity<Void> deleteById(Integer id);
}
