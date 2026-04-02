package com.example.clothes.service;

import com.example.clothes.model.Admin;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface AdminService {
    List<Admin> findAll();
    Optional<Admin> findById(Integer id) ;
    Admin save(Admin admin) ;
    ResponseEntity<Void> deleteById(Integer id);
}
