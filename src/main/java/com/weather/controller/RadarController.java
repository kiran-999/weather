package com.weather.controller;

import com.weather.model.RadarData;
import com.weather.service.RadarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/radar")
@CrossOrigin(origins = "*")
public class RadarController {

    @Autowired
    private RadarService radarService;

    @GetMapping("/current")
    public ResponseEntity<RadarData> getCurrentRadar(
            @RequestParam double lat,
            @RequestParam double lon) {
        try {
            RadarData radarData = radarService.getCurrentRadar(lat, lon);
            return ResponseEntity.ok(radarData);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/animation")
    public ResponseEntity<RadarData> getRadarAnimation(
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam(defaultValue = "6") int hours) {
        try {
            RadarData radarData = radarService.getRadarAnimation(lat, lon, hours);
            return ResponseEntity.ok(radarData);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/layers")
    public ResponseEntity<RadarData> getRadarLayers(
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam String layerType) {
        try {
            RadarData radarData = radarService.getRadarLayers(lat, lon, layerType);
            return ResponseEntity.ok(radarData);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
