package com.example.clothes.repository;

import com.example.clothes.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  AdminRepository extends JpaRepository<Admin, Integer> {
}
