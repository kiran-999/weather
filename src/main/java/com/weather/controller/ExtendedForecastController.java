package com.weather.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.weather.model.ExtendedForecast;
import com.weather.service.ExtendedForecastService;

@RestController
@RequestMapping("/api/extended-forecast")
@CrossOrigin(origins = "*")
public class ExtendedForecastController {

    @Autowired
    private ExtendedForecastService extendedForecastService;

    @GetMapping("/10-day")
    public ResponseEntity<List<ExtendedForecast>> getTenDayForecast(@RequestParam String city) {
        try {
            List<ExtendedForecast> forecast = extendedForecastService.getExtendedForecast(city, 10);
            return ResponseEntity.ok(forecast);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/14-day")
    public ResponseEntity<List<ExtendedForecast>> getFourteenDayForecast(@RequestParam String city) {
        try {
            List<ExtendedForecast> forecast = extendedForecastService.getExtendedForecast(city, 14);
            return ResponseEntity.ok(forecast);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/custom")
    public ResponseEntity<List<ExtendedForecast>> getCustomForecast(
            @RequestParam String city,
            @RequestParam(defaultValue = "7") int days) {
        try {
            if (days > 14) days = 14; // Limit to 14 days
            List<ExtendedForecast> forecast = extendedForecastService.getExtendedForecast(city, days);
            return ResponseEntity.ok(forecast);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
