# Weather App (OpenWeatherMap API)

> Java 21 Portfolio Project — by **Nikhil Kumar** | [GitHub](https://github.com/nikhil938112)

## Overview

Real-world HTTP API integration using Java's built-in HttpClient. Parses JSON responses with regex and displays current weather data.

## Tech Stack

- **Language:** Java 21, java.net.http.HttpClient, Regex, JSON Parsing

## Project Structure

```
13-weather-app/
├── src/                  # Java source files
│   └── com/nikhil/...
├── frontend/
│   └── index.html        # Web UI (open in browser)
└── README.md
```

## How to Run

### Java Backend (CLI)
```bash
# Compile
javac -d out -sourcepath src (Get-ChildItem -Recurse src -Filter *.java).FullName

# Run
java -cp out com.nikhil.weather.Main
```

### Web Frontend
Simply open `frontend/index.html` in any modern browser — no server needed!

## Key Concepts Demonstrated

- java.net.http.HttpClient (no external libraries!)
- HTTP GET requests with timeout handling
- Regex-based JSON field extraction
- Immutable value object (WeatherData)

---

*Part of Nikhil Kumar's Java portfolio — demonstrating Java 21 skills.*
