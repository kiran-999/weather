package com.weather.model;

import java.time.LocalDateTime;
import java.util.List;

public class SpecializedForecast {
    private String type; // aviation, marine, agricultural
    private LocalDateTime timestamp;
    private AviationData aviation;
    private MarineData marine;
    private AgriculturalData agricultural;

    public SpecializedForecast() {}

    public static class AviationData {
        private String metar;
        private String taf;
        private String turbulence;
        private String icingPotential;
        private int cloudCeiling;
        private double visibility;
        private List<String> warnings;

        public AviationData() {}

        // Getters and setters
        public String getMetar() { return metar; }
        public void setMetar(String metar) { this.metar = metar; }
        public String getTaf() { return taf; }
        public void setTaf(String taf) { this.taf = taf; }
        public String getTurbulence() { return turbulence; }
        public void setTurbulence(String turbulence) { this.turbulence = turbulence; }
        public String getIcingPotential() { return icingPotential; }
        public void setIcingPotential(String icingPotential) { this.icingPotential = icingPotential; }
        public int getCloudCeiling() { return cloudCeiling; }
        public void setCloudCeiling(int cloudCeiling) { this.cloudCeiling = cloudCeiling; }
        public double getVisibility() { return visibility; }
        public void setVisibility(double visibility) { this.visibility = visibility; }
        public List<String> getWarnings() { return warnings; }
        public void setWarnings(List<String> warnings) { this.warnings = warnings; }
    }

    public static class MarineData {
        private double waveHeight;
        private double wavePeriod;
        private String swellDirection;
        private double seaSurfaceTemp;
        private double tidalHeight;
        private String tidalDirection;
        private List<String> marineWarnings;

        public MarineData() {}

        // Getters and setters
        public double getWaveHeight() { return waveHeight; }
        public void setWaveHeight(double waveHeight) { this.waveHeight = waveHeight; }
        public double getWavePeriod() { return wavePeriod; }
        public void setWavePeriod(double wavePeriod) { this.wavePeriod = wavePeriod; }
        public String getSwellDirection() { return swellDirection; }
        public void setSwellDirection(String swellDirection) { this.swellDirection = swellDirection; }
        public double getSeaSurfaceTemp() { return seaSurfaceTemp; }
        public void setSeaSurfaceTemp(double seaSurfaceTemp) { this.seaSurfaceTemp = seaSurfaceTemp; }
        public double getTidalHeight() { return tidalHeight; }
        public void setTidalHeight(double tidalHeight) { this.tidalHeight = tidalHeight; }
        public String getTidalDirection() { return tidalDirection; }
        public void setTidalDirection(String tidalDirection) { this.tidalDirection = tidalDirection; }
        public List<String> getMarineWarnings() { return marineWarnings; }
        public void setMarineWarnings(List<String> marineWarnings) { this.marineWarnings = marineWarnings; }
    }

    public static class AgriculturalData {
        private double soilTempSurface;
        private double soilTemp10cm;
        private double soilTemp50cm;
        private double evapotranspiration;
        private int growingDegreeDays;
        private int frostRisk;
        private double soilMoisture;

        public AgriculturalData() {}

        // Getters and setters
        public double getSoilTempSurface() { return soilTempSurface; }
        public void setSoilTempSurface(double soilTempSurface) { this.soilTempSurface = soilTempSurface; }
        public double getSoilTemp10cm() { return soilTemp10cm; }
        public void setSoilTemp10cm(double soilTemp10cm) { this.soilTemp10cm = soilTemp10cm; }
        public double getSoilTemp50cm() { return soilTemp50cm; }
        public void setSoilTemp50cm(double soilTemp50cm) { this.soilTemp50cm = soilTemp50cm; }
        public double getEvapotranspiration() { return evapotranspiration; }
        public void setEvapotranspiration(double evapotranspiration) { this.evapotranspiration = evapotranspiration; }
        public int getGrowingDegreeDays() { return growingDegreeDays; }
        public void setGrowingDegreeDays(int growingDegreeDays) { this.growingDegreeDays = growingDegreeDays; }
        public int getFrostRisk() { return frostRisk; }
        public void setFrostRisk(int frostRisk) { this.frostRisk = frostRisk; }
        public double getSoilMoisture() { return soilMoisture; }
        public void setSoilMoisture(double soilMoisture) { this.soilMoisture = soilMoisture; }
    }

    // Getters and setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public AviationData getAviation() { return aviation; }
    public void setAviation(AviationData aviation) { this.aviation = aviation; }
    public MarineData getMarine() { return marine; }
    public void setMarine(MarineData marine) { this.marine = marine; }
    public AgriculturalData getAgricultural() { return agricultural; }
    public void setAgricultural(AgriculturalData agricultural) { this.agricultural = agricultural; }
}
