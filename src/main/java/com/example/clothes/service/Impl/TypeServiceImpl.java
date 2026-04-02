package com.example.clothes.service.Impl;

import com.example.clothes.model.Type;
import com.example.clothes.repository.TypeRepository;
import com.example.clothes.service.TypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TypeServiceImpl implements TypeService {

    private final TypeRepository typeRepository;

    public TypeServiceImpl(TypeRepository typeRepository) {this.typeRepository = typeRepository;}

    @Override
    public List<Type> findAll() {
        return typeRepository.findAll();
    }


    @Override
    public Type save(Type type) {
        return typeRepository.save(type);
    }


    @Override
    public ResponseEntity<Void> deleteById(Integer id) {
        typeRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
