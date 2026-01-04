package com.weather.model;

import java.time.LocalDateTime;
import java.util.List;

public class RadarData {
    private double latitude;
    private double longitude;
    private LocalDateTime timestamp;
    private List<RadarLayer> layers;
    private List<RadarFrame> animationFrames;

    public RadarData() {}

    public RadarData(double latitude, double longitude, LocalDateTime timestamp) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.timestamp = timestamp;
    }

    public static class RadarLayer {
        private String type; // precipitation, temperature, wind, cloud_cover
        private String url;
        private double opacity;
        private boolean visible;

        public RadarLayer() {}

        public RadarLayer(String type, String url, double opacity, boolean visible) {
            this.type = type;
            this.url = url;
            this.opacity = opacity;
            this.visible = visible;
        }

        // Getters and setters
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }
        public double getOpacity() { return opacity; }
        public void setOpacity(double opacity) { this.opacity = opacity; }
        public boolean isVisible() { return visible; }
        public void setVisible(boolean visible) { this.visible = visible; }
    }

    public static class RadarFrame {
        private LocalDateTime time;
        private String imageUrl;
        private double precipitationIntensity;

        public RadarFrame() {}

        public RadarFrame(LocalDateTime time, String imageUrl, double precipitationIntensity) {
            this.time = time;
            this.imageUrl = imageUrl;
            this.precipitationIntensity = precipitationIntensity;
        }

        // Getters and setters
        public LocalDateTime getTime() { return time; }
        public void setTime(LocalDateTime time) { this.time = time; }
        public String getImageUrl() { return imageUrl; }
        public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
        public double getPrecipitationIntensity() { return precipitationIntensity; }
        public void setPrecipitationIntensity(double precipitationIntensity) { this.precipitationIntensity = precipitationIntensity; }
    }

    // Getters and setters
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public List<RadarLayer> getLayers() { return layers; }
    public void setLayers(List<RadarLayer> layers) { this.layers = layers; }
    public List<RadarFrame> getAnimationFrames() { return animationFrames; }
    public void setAnimationFrames(List<RadarFrame> animationFrames) { this.animationFrames = animationFrames; }
}
