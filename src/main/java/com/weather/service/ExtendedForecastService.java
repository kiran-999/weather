package com.weather.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.weather.model.ExtendedForecast;

@Service
public class ExtendedForecastService {
    
    private final Random random = new Random();
    private final String[] weatherConditions = {
        "Sunny", "Partly Cloudy", "Cloudy", "Light Rain", "Heavy Rain", 
        "Thunderstorms", "Snow", "Fog", "Clear", "Scattered Showers"
    };
    
    private final String[] weatherIcons = {
        "☀️", "⛅", "☁️", "🌦️", "🌧️", "⛈️", "❄️", "🌫️", "🌙", "🌦️"
    };

    public List<ExtendedForecast> getExtendedForecast(String city, int days) {
        List<ExtendedForecast> forecast = new ArrayList<>();
        
        for (int i = 0; i < days; i++) {
            LocalDate date = LocalDate.now().plusDays(i);
            ExtendedForecast dayForecast = new ExtendedForecast();
            
            dayForecast.setDate(date);
            dayForecast.setDayOfWeek(date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH));
            
            double baseTemp = 15 + random.nextDouble() * 20;
            dayForecast.setHighTemp(baseTemp + random.nextDouble() * 5);
            dayForecast.setLowTemp(baseTemp - random.nextDouble() * 8);
            
            int conditionIndex = random.nextInt(weatherConditions.length);
            dayForecast.setDescription(weatherConditions[conditionIndex]);
            dayForecast.setIcon(weatherIcons[conditionIndex]);
            
            dayForecast.setHumidity(30 + random.nextInt(70));
            dayForecast.setPressure(1000 + random.nextDouble() * 50);
            dayForecast.setUvIndex(random.nextDouble() * 11);
            
            dayForecast.setDetailedSummary(generateDetailedSummary(dayForecast));
            dayForecast.setHourlyForecasts(generateHourlyForecasts(date, baseTemp));
            dayForecast.setSunMoonData(generateSunMoonData());
            
            forecast.add(dayForecast);
        }
        
        return forecast;
    }

    private String generateDetailedSummary(ExtendedForecast forecast) {
        return String.format("Expect %s conditions with temperatures ranging from %.1f°C to %.1f°C. " +
                "Humidity levels around %d%% with atmospheric pressure at %.1f hPa. UV index: %.1f",
                forecast.getDescription().toLowerCase(),
                forecast.getLowTemp(),
                forecast.getHighTemp(),
                forecast.getHumidity(),
                forecast.getPressure(),
                forecast.getUvIndex());
    }

    private List<ExtendedForecast.HourlyForecast> generateHourlyForecasts(LocalDate date, double baseTemp) {
        List<ExtendedForecast.HourlyForecast> hourlyForecasts = new ArrayList<>();
        
        for (int hour = 0; hour < 24; hour += 3) { // Every 3 hours
            ExtendedForecast.HourlyForecast hourly = new ExtendedForecast.HourlyForecast();
            
            LocalDateTime time = date.atTime(hour, 0);
            hourly.setTime(time);
            
            double tempVariation = (random.nextDouble() - 0.5) * 10;
            double hourlyTemp = baseTemp + tempVariation;
            hourly.setTemperature(hourlyTemp);
            hourly.setFeelsLike(hourlyTemp + (random.nextDouble() * 6 - 3));
            
            hourly.setHumidity(30 + random.nextInt(70));
            hourly.setWindSpeed(5 + random.nextDouble() * 25);
            hourly.setWindDirection(getRandomWindDirection());
            hourly.setPrecipitationChance(random.nextInt(101));
            hourly.setPrecipitationAmount(random.nextDouble() * 5);
            
            int iconIndex = random.nextInt(weatherIcons.length);
            hourly.setIcon(weatherIcons[iconIndex]);
            hourly.setDescription(weatherConditions[iconIndex]);
            
            hourlyForecasts.add(hourly);
        }
        
        return hourlyForecasts;
    }

    private ExtendedForecast.SunMoonData generateSunMoonData() {
        ExtendedForecast.SunMoonData sunMoon = new ExtendedForecast.SunMoonData();
        
        sunMoon.setSunrise("06:30 AM");
        sunMoon.setSunset("07:45 PM");
        sunMoon.setMoonrise("08:15 PM");
        sunMoon.setMoonset("06:45 AM");
        
        String[] moonPhases = {"New Moon", "Waxing Crescent", "First Quarter", "Waxing Gibbous", 
                              "Full Moon", "Waning Gibbous", "Last Quarter", "Waning Crescent"};
        sunMoon.setMoonPhase(moonPhases[random.nextInt(moonPhases.length)]);
        sunMoon.setMoonIllumination(random.nextInt(101));
        
        return sunMoon;
    }

    private String getRandomWindDirection() {
        String[] directions = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
        return directions[random.nextInt(directions.length)];
    }
}
