package com.weather.model;

import java.time.LocalDateTime;
import java.util.Map;

public class AirQualityData {
    private int aqi;
    private String category; // Good, Moderate, Unhealthy for Sensitive Groups, etc.
    private String primaryPollutant;
    private String healthMessage;
    private LocalDateTime timestamp;
    private Map<String, Double> pollutants; // PM2.5, PM10, O3, NO2, SO2, CO

    public AirQualityData() {}

    public AirQualityData(int aqi, String category, String primaryPollutant) {
        this.aqi = aqi;
        this.category = category;
        this.primaryPollutant = primaryPollutant;
        this.timestamp = LocalDateTime.now();
    }

    public String getColorCode() {
        return switch (category.toLowerCase()) {
            case "good" -> "#00E400";
            case "moderate" -> "#FFFF00";
            case "unhealthy for sensitive groups" -> "#FF7E00";
            case "unhealthy" -> "#FF0000";
            case "very unhealthy" -> "#8F3F97";
            case "hazardous" -> "#7E0023";
            default -> "#808080";
        };
    }

    // Getters and setters
    public int getAqi() { return aqi; }
    public void setAqi(int aqi) { this.aqi = aqi; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getPrimaryPollutant() { return primaryPollutant; }
    public void setPrimaryPollutant(String primaryPollutant) { this.primaryPollutant = primaryPollutant; }
    public String getHealthMessage() { return healthMessage; }
    public void setHealthMessage(String healthMessage) { this.healthMessage = healthMessage; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public Map<String, Double> getPollutants() { return pollutants; }
    public void setPollutants(Map<String, Double> pollutants) { this.pollutants = pollutants; }
}
