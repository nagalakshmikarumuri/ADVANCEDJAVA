package com.example.agrocare.service;

import com.example.agrocare.model.Scheme;
import com.example.agrocare.repository.schemes.SchemeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchemeService {
    private final SchemeRepository schemeRepository;

    public SchemeService(SchemeRepository schemeRepository) {
        this.schemeRepository = schemeRepository;
    }

    public List<Scheme> getAllSchemes() {
        return schemeRepository.findAll();
    }

    public Scheme getScheme(Long id) {
        return schemeRepository.findById(id).orElse(null);
    }
}