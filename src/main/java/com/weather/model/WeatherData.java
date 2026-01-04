package com.weather.model;

import java.time.LocalDateTime;

public class WeatherData {
    private String location;
    private String country;
    private double latitude;
    private double longitude;
    private double temperature;
    private String description;
    private String icon;
    private double feelsLike;
    private int humidity;
    private double windSpeed;
    private String windDirection;
    private double pressure;
    private double uvIndex;
    private double visibility;
    private String sunrise;
    private String sunset;
    private LocalDateTime timestamp;
    private AirQualityData airQuality;
    private MinuteCast minuteCast;

    public WeatherData() {}

    public WeatherData(String location, String country, double temperature, String description) {
        this.location = location;
        this.country = country;
        this.temperature = temperature;
        this.description = description;
    }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public double getFeelsLike() { return feelsLike; }
    public void setFeelsLike(double feelsLike) { this.feelsLike = feelsLike; }

    public int getHumidity() { return humidity; }
    public void setHumidity(int humidity) { this.humidity = humidity; }

    public double getWindSpeed() { return windSpeed; }
    public void setWindSpeed(double windSpeed) { this.windSpeed = windSpeed; }

    public String getWindDirection() { return windDirection; }
    public void setWindDirection(String windDirection) { this.windDirection = windDirection; }

    public String getSunrise() { return sunrise; }
    public void setSunrise(String sunrise) { this.sunrise = sunrise; }

    public String getSunset() { return sunset; }
    public void setSunset(String sunset) { this.sunset = sunset; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public double getPressure() { return pressure; }
    public void setPressure(double pressure) { this.pressure = pressure; }

    public double getUvIndex() { return uvIndex; }
    public void setUvIndex(double uvIndex) { this.uvIndex = uvIndex; }

    public double getVisibility() { return visibility; }
    public void setVisibility(double visibility) { this.visibility = visibility; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public AirQualityData getAirQuality() { return airQuality; }
    public void setAirQuality(AirQualityData airQuality) { this.airQuality = airQuality; }

    public MinuteCast getMinuteCast() { return minuteCast; }
    public void setMinuteCast(MinuteCast minuteCast) { this.minuteCast = minuteCast; }
}
