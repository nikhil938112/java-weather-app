package com.nikhil.weather;

import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.regex.*;

/**
 * HTTP client wrapper for OpenWeatherMap API.
 * Demonstrates: java.net.http.HttpClient, URI, basic JSON parsing.
 * API docs: https://openweathermap.org/api
 */
public class WeatherClient {

    // Replace with your FREE API key from https://openweathermap.org/api
    private static final String API_KEY  = "YOUR_API_KEY_HERE";
    private static final String BASE_URL = "https://api.openweathermap.org/data/2.5";

    private final HttpClient http;

    public WeatherClient() {
        this.http = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    public WeatherData getCurrentWeather(String city) throws Exception {
        String url = String.format("%s/weather?q=%s&appid=%s&units=metric",
                BASE_URL, city.replace(" ", "+"), API_KEY);
        String body = get(url);
        return parseCurrentWeather(body, city);
    }

    private String get(String url) throws Exception {
        HttpRequest req = HttpRequest.newBuilder(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();
        HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() != 200)
            throw new RuntimeException("API error " + resp.statusCode() + ": " + extract(resp.body(), "\"message\":\"([^\"]+)\""));
        return resp.body();
    }

    // ── Simple regex-based JSON parsing (no external libs needed) ─────────────

    private WeatherData parseCurrentWeather(String json, String city) {
        double temp    = Double.parseDouble(extract(json, "\"temp\":([\\d.]+)"));
        double feels   = Double.parseDouble(extract(json, "\"feels_like\":([\\d.]+)"));
        double tempMin = Double.parseDouble(extract(json, "\"temp_min\":([\\d.]+)"));
        double tempMax = Double.parseDouble(extract(json, "\"temp_max\":([\\d.]+)"));
        int    humidity= Integer.parseInt(extract(json, "\"humidity\":(\\d+)"));
        int    pressure= Integer.parseInt(extract(json, "\"pressure\":(\\d+)"));
        String desc    = extract(json, "\"description\":\"([^\"]+)\"");
        String icon    = extract(json, "\"icon\":\"([^\"]+)\"");
        double windSpd = Double.parseDouble(extract(json, "\"speed\":([\\d.]+)"));
        double visibility = Double.parseDouble(extract(json, "\"visibility\":(\\d+)"));
        String country = extract(json, "\"country\":\"([^\"]+)\"");

        return new WeatherData(city, country, temp, feels, tempMin, tempMax,
                humidity, pressure, desc, icon, windSpd, visibility / 1000.0);
    }

    private String extract(String json, String regex) {
        Matcher m = Pattern.compile(regex).matcher(json);
        return m.find() ? m.group(1) : "N/A";
    }
}
