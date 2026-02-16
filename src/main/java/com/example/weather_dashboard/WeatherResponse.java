package com.example.weather_dashboard;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponse {

    @JsonProperty("main")
    private Main main;

    @JsonProperty("weather")
    private List<Weather> weather;

    public double getTemp() {
        return main.getTemp();
    }

    public int getHumidity() {
        return main.getHumidity();
    }

    public String getDescription() {
        return weather.getFirst().getDescription();
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class Main {
        private double temp;
        private int humidity;

        public double getTemp() { return temp; }
        public int getHumidity() { return humidity; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class Weather {
        private String description;
        public String getDescription() { return description; }
    }
}
