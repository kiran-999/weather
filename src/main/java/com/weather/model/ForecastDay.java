package com.weather.model;

import java.util.List;

public class ForecastDay {
    private String dayOfWeek;
    private String date;
    private double highTemp;
    private double lowTemp;
    private String description;
    private String icon;
    private List<HourlyData> hourlyData;

    public ForecastDay() {}

    public ForecastDay(String dayOfWeek, double highTemp, double lowTemp, String description, String icon) {
        this.dayOfWeek = dayOfWeek;
        this.highTemp = highTemp;
        this.lowTemp = lowTemp;
        this.description = description;
        this.icon = icon;
    }

    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public double getHighTemp() { return highTemp; }
    public void setHighTemp(double highTemp) { this.highTemp = highTemp; }

    public double getLowTemp() { return lowTemp; }
    public void setLowTemp(double lowTemp) { this.lowTemp = lowTemp; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public List<HourlyData> getHourlyData() { return hourlyData; }
    public void setHourlyData(List<HourlyData> hourlyData) { this.hourlyData = hourlyData; }

    public static class HourlyData {
        private String time;
        private double temperature;
        private String icon;

        public HourlyData() {}

        public HourlyData(String time, double temperature, String icon) {
            this.time = time;
            this.temperature = temperature;
            this.icon = icon;
        }

        public String getTime() { return time; }
        public void setTime(String time) { this.time = time; }

        public double getTemperature() { return temperature; }
        public void setTemperature(double temperature) { this.temperature = temperature; }

        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }
    }
}
