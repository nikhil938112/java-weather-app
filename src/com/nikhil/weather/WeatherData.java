package com.nikhil.weather;

/**
 * Immutable data class for weather information.
 * Demonstrates: record-style immutable value object.
 */
public class WeatherData {

    private final String city;
    private final String country;
    private final double temp;
    private final double feelsLike;
    private final double tempMin;
    private final double tempMax;
    private final int    humidity;
    private final int    pressure;
    private final String description;
    private final String icon;
    private final double windSpeed;
    private final double visibilityKm;

    public WeatherData(String city, String country, double temp, double feelsLike,
                       double tempMin, double tempMax, int humidity, int pressure,
                       String description, String icon, double windSpeed, double visibilityKm) {
        this.city         = city;
        this.country      = country;
        this.temp         = temp;
        this.feelsLike    = feelsLike;
        this.tempMin      = tempMin;
        this.tempMax      = tempMax;
        this.humidity     = humidity;
        this.pressure     = pressure;
        this.description  = description;
        this.icon         = icon;
        this.windSpeed    = windSpeed;
        this.visibilityKm = visibilityKm;
    }

    public String getCity()          { return city; }
    public String getCountry()       { return country; }
    public double getTemp()          { return temp; }
    public double getFeelsLike()     { return feelsLike; }
    public double getTempMin()       { return tempMin; }
    public double getTempMax()       { return tempMax; }
    public int    getHumidity()      { return humidity; }
    public int    getPressure()      { return pressure; }
    public String getDescription()   { return description; }
    public String getIcon()          { return icon; }
    public double getWindSpeed()     { return windSpeed; }
    public double getVisibilityKm()  { return visibilityKm; }

    @Override
    public String toString() {
        return String.format("""
                ┌─────────────────────────────────────────────┐
                │  📍 %s, %s
                │  🌡  Temperature : %.1f°C (feels like %.1f°C)
                │  🌡  Min / Max   : %.1f°C / %.1f°C
                │  ☁  Condition   : %s
                │  💧 Humidity    : %d%%
                │  💨 Wind Speed  : %.1f m/s
                │  👁  Visibility  : %.1f km
                │  📊 Pressure    : %d hPa
                └─────────────────────────────────────────────┘""",
                city, country, temp, feelsLike, tempMin, tempMax,
                description, humidity, windSpeed, visibilityKm, pressure);
    }
}
