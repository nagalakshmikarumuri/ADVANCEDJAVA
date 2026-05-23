package com.example.agrocare.controllers;

import com.example.agrocare.dto.CropPriceRequest;
import com.example.agrocare.dto.CropPriceResponse;
import com.example.agrocare.service.CropPriceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CropPriceController {

    private final CropPriceService cropPriceService;

    public CropPriceController(CropPriceService cropPriceService) {
        this.cropPriceService = cropPriceService;
    }

    @PostMapping("/crop-prices")
    public ResponseEntity<?> getCropPrice(@Valid @RequestBody CropPriceRequest request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
        }

        CropPriceResponse response = cropPriceService.getPrice(request.getCrop(), request.getLocation());

        if (response == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                "No price data available for crop '" + request.getCrop() + "' in location '" + request.getLocation() + "'."
            );
        }

        return ResponseEntity.ok(response);
    }
}
