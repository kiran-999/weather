package com.weather.model;

import java.time.LocalDateTime;
import java.util.List;

public class MinuteCast {
    private String summary;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private List<MinuteData> minuteData;

    public MinuteCast() {}

    public MinuteCast(String summary, LocalDateTime startTime, LocalDateTime endTime) {
        this.summary = summary;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public static class MinuteData {
        private LocalDateTime time;
        private double precipitationIntensity;
        private int precipitationProbability;
        private String precipitationType; // rain, snow, sleet

        public MinuteData() {}

        public MinuteData(LocalDateTime time, double intensity, int probability, String type) {
            this.time = time;
            this.precipitationIntensity = intensity;
            this.precipitationProbability = probability;
            this.precipitationType = type;
        }

        // Getters and setters
        public LocalDateTime getTime() { return time; }
        public void setTime(LocalDateTime time) { this.time = time; }
        public double getPrecipitationIntensity() { return precipitationIntensity; }
        public void setPrecipitationIntensity(double precipitationIntensity) { this.precipitationIntensity = precipitationIntensity; }
        public int getPrecipitationProbability() { return precipitationProbability; }
        public void setPrecipitationProbability(int precipitationProbability) { this.precipitationProbability = precipitationProbability; }
        public String getPrecipitationType() { return precipitationType; }
        public void setPrecipitationType(String precipitationType) { this.precipitationType = precipitationType; }
    }

    // Getters and setters
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public List<MinuteData> getMinuteData() { return minuteData; }
    public void setMinuteData(List<MinuteData> minuteData) { this.minuteData = minuteData; }
}
