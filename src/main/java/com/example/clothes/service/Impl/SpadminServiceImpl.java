package com.example.clothes.service.Impl;

import com.example.clothes.model.Spadmin;
import com.example.clothes.repository.SpadminRepository;
import com.example.clothes.service.SpadminService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class SpadminServiceImpl implements SpadminService {

  private final SpadminRepository spadminRepository;

    public SpadminServiceImpl(SpadminRepository spadminRepository) {
        this.spadminRepository = spadminRepository;
    }

    @Override
    public List<Spadmin> findAll() {
        return spadminRepository.findAll();
    }

    @Override
    public Optional<Spadmin> findById(Integer id) {
        return spadminRepository.findById(id);
    }

    @Override
    public Spadmin save(Spadmin spadmin) {
        return spadminRepository.save(spadmin);
    }


    @Override
    public ResponseEntity<Void> deleteById(Integer id) {
        spadminRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
