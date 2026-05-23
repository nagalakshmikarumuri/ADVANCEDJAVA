package com.example.agrocare.controllers;

import com.example.agrocare.model.Scheme;
import com.example.agrocare.repository.schemes.SchemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/schemes")
@CrossOrigin(origins = "*")
public class SchemeController {

    @Autowired
    private SchemeRepository schemeRepository;

    // ✅ Get all schemes
    @GetMapping
    public List<Scheme> getAllSchemes() {
        return schemeRepository.findAll();
    }

    // ✅ Get one scheme by ID
    @GetMapping("/{id}")
    public ResponseEntity<Scheme> getSchemeById(@PathVariable Long id) {
        Optional<Scheme> scheme = schemeRepository.findById(id);
        return scheme.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ Add a new scheme
    @PostMapping
    public Scheme createScheme(@RequestBody Scheme scheme) {
        return schemeRepository.save(scheme);
    }

    // ✅ Update a scheme
    @PutMapping("/{id}")
    public ResponseEntity<Scheme> updateScheme(@PathVariable Long id, @RequestBody Scheme schemeDetails) {
        return schemeRepository.findById(id).map(scheme -> {
            scheme.setName(schemeDetails.getName());
            scheme.setCategory(schemeDetails.getCategory());
            scheme.setDescription(schemeDetails.getDescription());
            scheme.setShortDescription(schemeDetails.getShortDescription());
            scheme.setBenefits(schemeDetails.getBenefits());
            scheme.setEligibility(schemeDetails.getEligibility());
            scheme.setMinistry(schemeDetails.getMinistry());
            scheme.setMinistryCode(schemeDetails.getMinistryCode());
            scheme.setState(schemeDetails.getState());
            scheme.setCoverage(schemeDetails.getCoverage());
            scheme.setApplicationUrl(schemeDetails.getApplicationUrl());
            scheme.setHelpline(schemeDetails.getHelpline());
            scheme.setEmail(schemeDetails.getEmail());
            scheme.setWebsite(schemeDetails.getWebsite());
            scheme.setMaxBenefit(schemeDetails.getMaxBenefit());
            scheme.setTotalBeneficiaries(schemeDetails.getTotalBeneficiaries());
            scheme.setBudgetAllocated(schemeDetails.getBudgetAllocated());
            scheme.setLaunchDate(schemeDetails.getLaunchDate());
            scheme.setLastUpdated(schemeDetails.getLastUpdated());
            scheme.setImportantNotes(schemeDetails.getImportantNotes());
            return ResponseEntity.ok(schemeRepository.save(scheme));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ Delete a scheme
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScheme(@PathVariable Long id) {
        return schemeRepository.findById(id).map(scheme -> {
            schemeRepository.delete(scheme);
            return ResponseEntity.ok().<Void>build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}