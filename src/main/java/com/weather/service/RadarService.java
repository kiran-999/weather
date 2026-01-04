package com.weather.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.weather.model.RadarData;

@Service
public class RadarService {

    public RadarData getCurrentRadar(double lat, double lon) {
        RadarData radarData = new RadarData(lat, lon, LocalDateTime.now());
        
        // Mock radar layers
        List<RadarData.RadarLayer> layers = new ArrayList<>();
        layers.add(new RadarData.RadarLayer("precipitation", "/api/radar/tiles/precipitation", 0.8, true));
        layers.add(new RadarData.RadarLayer("temperature", "/api/radar/tiles/temperature", 0.6, false));
        layers.add(new RadarData.RadarLayer("wind", "/api/radar/tiles/wind", 0.7, false));
        layers.add(new RadarData.RadarLayer("cloud_cover", "/api/radar/tiles/clouds", 0.5, false));
        
        radarData.setLayers(layers);
        return radarData;
    }

    public RadarData getRadarAnimation(double lat, double lon, int hours) {
        RadarData radarData = new RadarData(lat, lon, LocalDateTime.now());
        
        // Mock animation frames
        List<RadarData.RadarFrame> frames = new ArrayList<>();
        LocalDateTime currentTime = LocalDateTime.now().minusHours(hours);
        
        for (int i = 0; i <= hours * 4; i++) { // 15-minute intervals
            LocalDateTime frameTime = currentTime.plusMinutes(i * 15);
            double intensity = Math.random() * 10; // Random precipitation intensity
            
            frames.add(new RadarData.RadarFrame(
                frameTime,
                "/api/radar/frames/" + frameTime.toString(),
                intensity
            ));
        }
        
        radarData.setAnimationFrames(frames);
        return radarData;
    }

    public RadarData getRadarLayers(double lat, double lon, String layerType) {
        RadarData radarData = new RadarData(lat, lon, LocalDateTime.now());
        
        List<RadarData.RadarLayer> layers = new ArrayList<>();
        
        switch (layerType.toLowerCase()) {
            case "precipitation":
                layers.add(new RadarData.RadarLayer("precipitation", "/api/radar/tiles/precipitation", 0.8, true));
                break;
            case "temperature":
                layers.add(new RadarData.RadarLayer("temperature", "/api/radar/tiles/temperature", 0.6, true));
                break;
            case "wind":
                layers.add(new RadarData.RadarLayer("wind", "/api/radar/tiles/wind", 0.7, true));
                break;
            case "clouds":
                layers.add(new RadarData.RadarLayer("cloud_cover", "/api/radar/tiles/clouds", 0.5, true));
                break;
            default:
                // Return all layers
                layers.add(new RadarData.RadarLayer("precipitation", "/api/radar/tiles/precipitation", 0.8, true));
                layers.add(new RadarData.RadarLayer("temperature", "/api/radar/tiles/temperature", 0.6, false));
                layers.add(new RadarData.RadarLayer("wind", "/api/radar/tiles/wind", 0.7, false));
                layers.add(new RadarData.RadarLayer("cloud_cover", "/api/radar/tiles/clouds", 0.5, false));
        }
        
        radarData.setLayers(layers);
        return radarData;
    }
}
