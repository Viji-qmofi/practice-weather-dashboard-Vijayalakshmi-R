package com.example.weather_dashboard;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    private final String apiKey;

    public WeatherService(@Value("${weather.api.key}") String apiKey) {
        this.apiKey = apiKey;
    }
    private static final String BASE_URL =
            "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=imperial";

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponse getWeatherByCity(String city) {
        String url = String.format(BASE_URL, city, apiKey);
        return restTemplate.getForObject(url, WeatherResponse.class);
    }
}

