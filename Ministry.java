package com.example.agrocare.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ministries")   // ✅ Optional: Explicitly name the table
@Data                        // ✅ Lombok: generates getters, setters, toString, equals, hashCode
@NoArgsConstructor           // ✅ Default constructor
@AllArgsConstructor          // ✅ Constructor with all fields
@Builder                     // ✅ Builder pattern
public class Ministry {

    @Id
    private String code;     // ✅ Primary key (unique code like "AGRI", "HEALTH")

    private String name;     // ✅ Ministry name (e.g., "Ministry of Agriculture")
}