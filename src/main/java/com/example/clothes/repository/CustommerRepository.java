package com.example.clothes.repository;

import com.example.clothes.model.Admin;
import com.example.clothes.model.Custommer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  CustommerRepository extends JpaRepository<Custommer, Long> {
}
