package com.weather.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.weather.model.SpecializedForecast;
import com.weather.service.SpecializedForecastService;

@RestController
@RequestMapping("/api/specialized")
@CrossOrigin(origins = "*")
public class SpecializedForecastController {

    @Autowired
    private SpecializedForecastService specializedForecastService;

    @GetMapping("/aviation")
    public ResponseEntity<SpecializedForecast> getAviationForecast(@RequestParam String location) {
        try {
            SpecializedForecast forecast = specializedForecastService.getAviationForecast(location);
            return ResponseEntity.ok(forecast);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/marine")
    public ResponseEntity<SpecializedForecast> getMarineForecast(@RequestParam String location) {
        try {
            SpecializedForecast forecast = specializedForecastService.getMarineForecast(location);
            return ResponseEntity.ok(forecast);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/agricultural")
    public ResponseEntity<SpecializedForecast> getAgriculturalForecast(@RequestParam String location) {
        try {
            SpecializedForecast forecast = specializedForecastService.getAgriculturalForecast(location);
            return ResponseEntity.ok(forecast);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
