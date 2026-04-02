package com.example.clothes.service.Impl;

import com.example.clothes.model.Size;
import com.example.clothes.repository.SizeRepository;
import com.example.clothes.service.SizeService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SizeServiceImpl implements SizeService {

    private final SizeRepository sizeRepository;

    public SizeServiceImpl(SizeRepository sizeRepository) {this.sizeRepository = sizeRepository;}

    @Override
    public List<Size> findAll() {
        return sizeRepository.findAll();
    }


    @Override
    public Size save(Size size) {
        return sizeRepository.save(size);
    }


    @Override
    public ResponseEntity<Void> deleteById(Integer id) {
        sizeRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
