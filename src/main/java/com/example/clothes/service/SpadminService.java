package com.example.clothes.service;

import com.example.clothes.model.Spadmin;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface SpadminService {
    List<Spadmin> findAll();
    Optional<Spadmin> findById(Integer id) ;
    Spadmin save(Spadmin spadmin) ;
    ResponseEntity<Void> deleteById(Integer id);
}
