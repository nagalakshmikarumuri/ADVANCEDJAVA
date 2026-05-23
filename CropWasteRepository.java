package com.example.agrocare.repository.cropwaste;

import com.example.agrocare.model.CropWaste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CropWasteRepository extends JpaRepository<CropWaste, Long> {
    // Spring Data JPA provides CRUD automatically
}