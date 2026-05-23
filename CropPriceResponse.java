package com.example.agrocare.dto;
public class CropPriceResponse {
    private String price;
    private String unit;
    private String change;
    private String trend; // "up" or "down"
    private String market;

    // Constructor
    public CropPriceResponse(String price, String unit, String change, String trend, String market) {
        this.price = price;
        this.unit = unit;
        this.change = change;
        this.trend = trend;
        this.market = market;
    }

    // Getters and setters

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getChange() {
        return change;
    }

    public void setChange(String change) {
        this.change = change;
    }

    public String getTrend() {
        return trend;
    }

    public void setTrend(String trend) {
        this.trend = trend;
    }

    public String getMarket() {
        return market;
    }

    public void setMarket(String market) {
        this.market = market;
    }
}