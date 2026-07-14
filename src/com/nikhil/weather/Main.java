package com.nikhil.weather;

import java.util.Scanner;

/**
 * CLI entry point — Weather App.
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final WeatherClient client = new WeatherClient();

    public static void main(String[] args) {
        System.out.println("""
                ╔════════════════════════════════════════════╗
                ║   WEATHER APP  🌤  by Nikhil Kumar  v1.0  ║
                ║   Powered by OpenWeatherMap API            ║
                ╚════════════════════════════════════════════╝
                  ⚠  Set your API key in WeatherClient.java
                     Get free key: https://openweathermap.org/api
                """);

        boolean running = true;
        while (running) {
            System.out.println("  1. Get weather for a city");
            System.out.println("  0. Exit");
            System.out.print("  Choice: ");
            String choice = sc.nextLine().trim();
            running = switch (choice) {
                case "1" -> { lookupWeather(); yield true; }
                case "0" -> { System.out.println("  Stay dry! ☔"); yield false; }
                default  -> true;
            };
        }
    }

    private static void lookupWeather() {
        System.out.print("  Enter city name: ");
        String city = sc.nextLine().trim();
        if (city.isBlank()) { System.out.println("  City name cannot be empty."); return; }
        try {
            System.out.println("  Fetching weather data...");
            WeatherData data = client.getCurrentWeather(city);
            System.out.println(data);
        } catch (Exception e) {
            System.out.println("  ✗ Error: " + e.getMessage());
            System.out.println("  (Tip: Make sure your API key is set correctly.)");
        }
    }
}
