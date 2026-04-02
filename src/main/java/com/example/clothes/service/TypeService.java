package com.example.clothes.service;

import com.example.clothes.model.Type;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface TypeService {
    List<Type> findAll();
    Type save(Type size) ;
    ResponseEntity<Void> deleteById(Integer id);
}
