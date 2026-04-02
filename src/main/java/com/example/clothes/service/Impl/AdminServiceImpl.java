package com.example.clothes.service.Impl;

import com.example.clothes.model.Admin;
import com.example.clothes.repository.AdminRepository;
import com.example.clothes.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {

  private final AdminRepository adminRepository;

    public AdminServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public List<Admin> findAll() {
        return adminRepository.findAll();
    }

    @Override
    public Optional<Admin> findById(Integer id) {
        return adminRepository.findById(id);
    }

    @Override
    public Admin save(Admin admin) {
        return adminRepository.save(admin);
    }


    @Override
    public ResponseEntity<Void> deleteById(Integer id) {
        adminRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
