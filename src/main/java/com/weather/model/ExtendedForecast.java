package com.weather.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ExtendedForecast {
    private LocalDate date;
    private String dayOfWeek;
    private double highTemp;
    private double lowTemp;
    private int humidity;
    private double pressure;
    private double uvIndex;
    private String description;
    private String detailedSummary;
    private String icon;
    private List<HourlyForecast> hourlyForecasts;
    private SunMoonData sunMoonData;

    public ExtendedForecast() {}

    public static class HourlyForecast {
        private LocalDateTime time;
        private double temperature;
        private double feelsLike;
        private int humidity;
        private double windSpeed;
        private String windDirection;
        private int precipitationChance;
        private double precipitationAmount;
        private String icon;
        private String description;

        public HourlyForecast() {}

        // Getters and setters
        public LocalDateTime getTime() { return time; }
        public void setTime(LocalDateTime time) { this.time = time; }
        public double getTemperature() { return temperature; }
        public void setTemperature(double temperature) { this.temperature = temperature; }
        public double getFeelsLike() { return feelsLike; }
        public void setFeelsLike(double feelsLike) { this.feelsLike = feelsLike; }
        public int getHumidity() { return humidity; }
        public void setHumidity(int humidity) { this.humidity = humidity; }
        public double getWindSpeed() { return windSpeed; }
        public void setWindSpeed(double windSpeed) { this.windSpeed = windSpeed; }
        public String getWindDirection() { return windDirection; }
        public void setWindDirection(String windDirection) { this.windDirection = windDirection; }
        public int getPrecipitationChance() { return precipitationChance; }
        public void setPrecipitationChance(int precipitationChance) { this.precipitationChance = precipitationChance; }
        public double getPrecipitationAmount() { return precipitationAmount; }
        public void setPrecipitationAmount(double precipitationAmount) { this.precipitationAmount = precipitationAmount; }
        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    public static class SunMoonData {
        private String sunrise;
        private String sunset;
        private String moonrise;
        private String moonset;
        private String moonPhase;
        private int moonIllumination;

        public SunMoonData() {}

        // Getters and setters
        public String getSunrise() { return sunrise; }
        public void setSunrise(String sunrise) { this.sunrise = sunrise; }
        public String getSunset() { return sunset; }
        public void setSunset(String sunset) { this.sunset = sunset; }
        public String getMoonrise() { return moonrise; }
        public void setMoonrise(String moonrise) { this.moonrise = moonrise; }
        public String getMoonset() { return moonset; }
        public void setMoonset(String moonset) { this.moonset = moonset; }
        public String getMoonPhase() { return moonPhase; }
        public void setMoonPhase(String moonPhase) { this.moonPhase = moonPhase; }
        public int getMoonIllumination() { return moonIllumination; }
        public void setMoonIllumination(int moonIllumination) { this.moonIllumination = moonIllumination; }
    }

    // Getters and setters
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    public double getHighTemp() { return highTemp; }
    public void setHighTemp(double highTemp) { this.highTemp = highTemp; }
    public double getLowTemp() { return lowTemp; }
    public void setLowTemp(double lowTemp) { this.lowTemp = lowTemp; }
    public int getHumidity() { return humidity; }
    public void setHumidity(int humidity) { this.humidity = humidity; }
    public double getPressure() { return pressure; }
    public void setPressure(double pressure) { this.pressure = pressure; }
    public double getUvIndex() { return uvIndex; }
    public void setUvIndex(double uvIndex) { this.uvIndex = uvIndex; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDetailedSummary() { return detailedSummary; }
    public void setDetailedSummary(String detailedSummary) { this.detailedSummary = detailedSummary; }
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    public List<HourlyForecast> getHourlyForecasts() { return hourlyForecasts; }
    public void setHourlyForecasts(List<HourlyForecast> hourlyForecasts) { this.hourlyForecasts = hourlyForecasts; }
    public SunMoonData getSunMoonData() { return sunMoonData; }
    public void setSunMoonData(SunMoonData sunMoonData) { this.sunMoonData = sunMoonData; }
}
