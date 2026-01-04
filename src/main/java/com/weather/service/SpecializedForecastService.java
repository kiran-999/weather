package com.weather.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.weather.model.SpecializedForecast;

@Service
public class SpecializedForecastService {
    
    private final Random random = new Random();

    public SpecializedForecast getAviationForecast(String location) {
        SpecializedForecast forecast = new SpecializedForecast();
        forecast.setType("aviation");
        forecast.setTimestamp(LocalDateTime.now());
        
        SpecializedForecast.AviationData aviation = new SpecializedForecast.AviationData();
        aviation.setMetar("METAR KJFK 121251Z 24016G24KT 10SM FEW250 M04/M17 A3034 RMK AO2 SLP285");
        aviation.setTaf("TAF KJFK 121120Z 1212/1318 24016G22KT P6SM FEW250");
        aviation.setTurbulence(getTurbulenceLevel());
        aviation.setIcingPotential(getIcingLevel());
        aviation.setCloudCeiling(1000 + random.nextInt(9000));
        aviation.setVisibility(5 + random.nextDouble() * 15);
        
        List<String> warnings = new ArrayList<>();
        if (random.nextBoolean()) warnings.add("Low visibility due to fog");
        if (random.nextBoolean()) warnings.add("Moderate turbulence expected");
        aviation.setWarnings(warnings);
        
        forecast.setAviation(aviation);
        return forecast;
    }

    public SpecializedForecast getMarineForecast(String location) {
        SpecializedForecast forecast = new SpecializedForecast();
        forecast.setType("marine");
        forecast.setTimestamp(LocalDateTime.now());
        
        SpecializedForecast.MarineData marine = new SpecializedForecast.MarineData();
        marine.setWaveHeight(1 + random.nextDouble() * 4);
        marine.setWavePeriod(5 + random.nextDouble() * 10);
        marine.setSwellDirection(getRandomDirection());
        marine.setSeaSurfaceTemp(15 + random.nextDouble() * 15);
        marine.setTidalHeight(random.nextDouble() * 3);
        marine.setTidalDirection(random.nextBoolean() ? "Rising" : "Falling");
        
        List<String> marineWarnings = new ArrayList<>();
        if (random.nextBoolean()) marineWarnings.add("Small craft advisory");
        if (random.nextBoolean()) marineWarnings.add("High surf warning");
        marine.setMarineWarnings(marineWarnings);
        
        forecast.setMarine(marine);
        return forecast;
    }

    public SpecializedForecast getAgriculturalForecast(String location) {
        SpecializedForecast forecast = new SpecializedForecast();
        forecast.setType("agricultural");
        forecast.setTimestamp(LocalDateTime.now());
        
        SpecializedForecast.AgriculturalData agricultural = new SpecializedForecast.AgriculturalData();
        agricultural.setSoilTempSurface(10 + random.nextDouble() * 20);
        agricultural.setSoilTemp10cm(12 + random.nextDouble() * 18);
        agricultural.setSoilTemp50cm(14 + random.nextDouble() * 16);
        agricultural.setEvapotranspiration(2 + random.nextDouble() * 6);
        agricultural.setGrowingDegreeDays(random.nextInt(300));
        agricultural.setFrostRisk(random.nextInt(101));
        agricultural.setSoilMoisture(20 + random.nextDouble() * 60);
        
        forecast.setAgricultural(agricultural);
        return forecast;
    }

    private String getTurbulenceLevel() {
        String[] levels = {"None", "Light", "Moderate", "Severe"};
        return levels[random.nextInt(levels.length)];
    }

    private String getIcingLevel() {
        String[] levels = {"None", "Trace", "Light", "Moderate", "Heavy"};
        return levels[random.nextInt(levels.length)];
    }

    private String getRandomDirection() {
        String[] directions = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
        return directions[random.nextInt(directions.length)];
    }
}
