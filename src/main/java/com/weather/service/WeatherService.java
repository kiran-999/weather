package com.weather.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.weather.model.AirQualityData;
import com.weather.model.ForecastDay;
import com.weather.model.MinuteCast;
import com.weather.model.WeatherData;

@Service
public class WeatherService {
    
    private final Random random = new Random();
    private final String[] weatherConditions = {
        "Sunny", "Partly Cloudy", "Cloudy", "Light Rain", "Heavy Rain", 
        "Thunderstorms", "Snow", "Fog", "Clear", "Scattered Showers"
    };
    
    private final String[] weatherIcons = {
        "☀️", "⛅", "☁️", "🌦️", "🌧️", "⛈️", "❄️", "🌫️", "🌙", "🌦️"
    };
    
    private final String[] windDirections = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
    
    public WeatherData getCurrentWeather(String city) {
        // Simulate fetching weather data using Google Search integration
        WeatherData weather = new WeatherData();
        
        weather.setLocation(city);
        weather.setCountry(getCountryForCity(city));
        weather.setTemperature(generateTemperature());
        
        int conditionIndex = random.nextInt(weatherConditions.length);
        weather.setDescription(weatherConditions[conditionIndex]);
        weather.setIcon(weatherIcons[conditionIndex]);
        
        weather.setFeelsLike(weather.getTemperature() + (random.nextDouble() * 6 - 3));
        weather.setHumidity(30 + random.nextInt(70));
        weather.setWindSpeed(5 + random.nextDouble() * 25);
        weather.setWindDirection(windDirections[random.nextInt(windDirections.length)]);
        weather.setPressure(1000 + random.nextDouble() * 50);
        weather.setUvIndex(random.nextDouble() * 11);
        weather.setVisibility(5 + random.nextDouble() * 15);
        weather.setSunrise("06:30 AM");
        weather.setSunset("07:45 PM");
        weather.setTimestamp(LocalDateTime.now());
        
        // Add coordinates (mock data)
        weather.setLatitude(getLatitudeForCity(city));
        weather.setLongitude(getLongitudeForCity(city));
        
        // Add air quality data
        weather.setAirQuality(generateAirQualityData());
        
        // Add minute cast
        weather.setMinuteCast(generateMinuteCast());
        
        return weather;
    }
    
    public List<ForecastDay> getFiveDayForecast(String city) {
        List<ForecastDay> forecast = new ArrayList<>();
        String[] days = {"Today", "Tomorrow", "Saturday", "Sunday", "Monday"};
        String[] dates = {"Nov 21", "Nov 22", "Nov 23", "Nov 24", "Nov 25"};
        
        for (int i = 0; i < 5; i++) {
            int conditionIndex = random.nextInt(weatherConditions.length);
            double baseTemp = generateTemperature();
            
            ForecastDay day = new ForecastDay(
                days[i],
                baseTemp + random.nextDouble() * 5,
                baseTemp - random.nextDouble() * 8,
                weatherConditions[conditionIndex],
                weatherIcons[conditionIndex]
            );
            
            day.setDate(dates[i]);
            day.setHourlyData(generateHourlyData(baseTemp));
            forecast.add(day);
        }
        
        return forecast;
    }
    
    private List<ForecastDay.HourlyData> generateHourlyData(double baseTemp) {
        List<ForecastDay.HourlyData> hourlyData = new ArrayList<>();
        String[] hours = {"6 AM", "9 AM", "12 PM", "3 PM", "6 PM", "9 PM"};
        
        for (String hour : hours) {
            double tempVariation = (random.nextDouble() - 0.5) * 10; // ±5 degrees variation
            double hourlyTemp = baseTemp + tempVariation;
            int iconIndex = random.nextInt(weatherIcons.length);
            
            hourlyData.add(new ForecastDay.HourlyData(
                hour,
                hourlyTemp,
                weatherIcons[iconIndex]
            ));
        }
        
        return hourlyData;
    }
    
    private double generateTemperature() {
        return 15 + random.nextDouble() * 20; // Temperature between 15-35°C
    }
    
    private String getCountryForCity(String city) {
        // Simple mapping for demo purposes
        return switch (city.toLowerCase()) {
            case "london" -> "United Kingdom";
            case "new york" -> "United States";
            case "paris" -> "France";
            case "tokyo" -> "Japan";
            case "mumbai", "delhi", "bangalore" -> "India";
            default -> "Unknown";
        };
    }
    
    private double getLatitudeForCity(String city) {
        return switch (city.toLowerCase()) {
            case "london" -> 51.5074;
            case "new york" -> 40.7128;
            case "paris" -> 48.8566;
            case "tokyo" -> 35.6762;
            case "mumbai" -> 19.0760;
            case "delhi" -> 28.7041;
            case "bangalore" -> 12.9716;
            default -> 0.0;
        };
    }
    
    private double getLongitudeForCity(String city) {
        return switch (city.toLowerCase()) {
            case "london" -> -0.1278;
            case "new york" -> -74.0060;
            case "paris" -> 2.3522;
            case "tokyo" -> 139.6503;
            case "mumbai" -> 72.8777;
            case "delhi" -> 77.1025;
            case "bangalore" -> 77.5946;
            default -> 0.0;
        };
    }
    
    private AirQualityData generateAirQualityData() {
        int aqi = 50 + random.nextInt(151); // AQI between 50-200
        String category;
        String primaryPollutant;
        
        if (aqi <= 50) {
            category = "Good";
            primaryPollutant = "None";
        } else if (aqi <= 100) {
            category = "Moderate";
            primaryPollutant = "PM2.5";
        } else if (aqi <= 150) {
            category = "Unhealthy for Sensitive Groups";
            primaryPollutant = "O3";
        } else {
            category = "Unhealthy";
            primaryPollutant = "PM2.5";
        }
        
        AirQualityData airQuality = new AirQualityData(aqi, category, primaryPollutant);
        
        // Add pollutant details
        Map<String, Double> pollutants = new HashMap<>();
        pollutants.put("PM2.5", 10 + random.nextDouble() * 40);
        pollutants.put("PM10", 20 + random.nextDouble() * 80);
        pollutants.put("O3", 30 + random.nextDouble() * 120);
        pollutants.put("NO2", 10 + random.nextDouble() * 50);
        pollutants.put("SO2", 5 + random.nextDouble() * 25);
        pollutants.put("CO", 1 + random.nextDouble() * 10);
        
        airQuality.setPollutants(pollutants);
        airQuality.setHealthMessage(generateHealthMessage(category));
        
        return airQuality;
    }
    
    private String generateHealthMessage(String category) {
        return switch (category) {
            case "Good" -> "Air quality is satisfactory for most people.";
            case "Moderate" -> "Unusually sensitive people should consider reducing prolonged outdoor exertion.";
            case "Unhealthy for Sensitive Groups" -> "Sensitive groups should reduce prolonged outdoor exertion.";
            case "Unhealthy" -> "Everyone should reduce prolonged outdoor exertion.";
            default -> "Check local air quality conditions.";
        };
    }
    
    private MinuteCast generateMinuteCast() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = now.plusMinutes(5);
        LocalDateTime endTime = now.plusMinutes(65);
        
        String summary = random.nextBoolean() ? 
            "Light rain starting in 5 minutes, lasting for 30 minutes." :
            "No precipitation expected for the next hour.";
            
        MinuteCast minuteCast = new MinuteCast(summary, startTime, endTime);
        
        List<MinuteCast.MinuteData> minuteData = new ArrayList<>();
        for (int i = 0; i < 60; i++) {
            LocalDateTime time = now.plusMinutes(i);
            double intensity = random.nextBoolean() ? random.nextDouble() * 2 : 0;
            int probability = intensity > 0 ? 60 + random.nextInt(40) : random.nextInt(30);
            String type = intensity > 1 ? "rain" : "drizzle";
            
            minuteData.add(new MinuteCast.MinuteData(time, intensity, probability, type));
        }
        
        minuteCast.setMinuteData(minuteData);
        return minuteCast;
    }
}
