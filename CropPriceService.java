package com.example.agrocare.service;

import com.example.agrocare.dto.CropPriceResponse;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.HashMap;

@Service
public class CropPriceService {

    // Sample data mimicking frontend example (keys lowercase)
    private static final Map<String, Map<String, CropPriceResponse>> sampleData = new HashMap<>();

    static {
        Map<String, CropPriceResponse> ricePrices = new HashMap<>();
        ricePrices.put("delhi", new CropPriceResponse("₹2,850", "per quintal", "+2.5%", "up", "Azadpur Mandi"));
        ricePrices.put("mumbai", new CropPriceResponse("₹3,100", "per quintal", "+1.8%", "up", "Vashi APMC"));
        ricePrices.put("chennai", new CropPriceResponse("₹2,950", "per quintal", "-0.5%", "down", "Koyambedu Market"));

        Map<String, CropPriceResponse> wheatPrices = new HashMap<>();
        wheatPrices.put("delhi", new CropPriceResponse("₹2,200", "per quintal", "+3.2%", "up", "Azadpur Mandi"));
        wheatPrices.put("mumbai", new CropPriceResponse("₹2,350", "per quintal", "+2.1%", "up", "Vashi APMC"));
        wheatPrices.put("punjab", new CropPriceResponse("₹2,150", "per quintal", "+1.5%", "up", "Ludhiana Mandi"));

        Map<String, CropPriceResponse> tomatoPrices = new HashMap<>();
        tomatoPrices.put("delhi", new CropPriceResponse("₹45", "per kg", "-5.2%", "down", "Azadpur Mandi"));
        tomatoPrices.put("mumbai", new CropPriceResponse("₹52", "per kg", "-3.8%", "down", "Vashi APMC"));
        tomatoPrices.put("bangalore", new CropPriceResponse("₹38", "per kg", "-2.1%", "down", "Yeshwanthpur Market"));

        sampleData.put("rice", ricePrices);
        sampleData.put("wheat", wheatPrices);
        sampleData.put("tomato", tomatoPrices);
    }

    /**
     * Returns price info for given crop and location.
     * Returns null if not found.
     */
    public CropPriceResponse getPrice(String crop, String location) {
        if (crop == null || location == null) {
            return null;
        }
        Map<String, CropPriceResponse> locationMap = sampleData.get(crop.toLowerCase());
        if (locationMap == null) {
            return null;
        }
        return locationMap.get(location.toLowerCase());
    }
}