package com.example.clothes.repository;

import com.example.clothes.model.Size;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  SizeRepository extends JpaRepository<Size, Integer> {
}
