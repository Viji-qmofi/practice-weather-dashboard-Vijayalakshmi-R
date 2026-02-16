package com.example.weather_dashboard;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class WeatherConsoleRunner implements CommandLineRunner {


    private final WeatherService weatherService;

    public WeatherConsoleRunner(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n🌤 Morning Routine Weather App");
            System.out.println("1. Chennai");
            System.out.println("2. New York");
            System.out.println("3. London");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();


            if (choice == 4) {
                System.out.println("Goodbye!");
                break; // exit the loop
            }

            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice\nPlease try options between 1 and 3");
                continue; // back to menu
            }

            String city = switch (choice) {
                case 1 -> "Austin";
                case 2 -> "New York";
                case 3 -> "London";
                default ->  {
                    System.out.println("Try again");

                    yield "";
                }
            };

            WeatherResponse weather = weatherService.getWeatherByCity(city);
            printWeather(city, weather);
        }
    }

    private void printWeather(String city, WeatherResponse weather) {
        System.out.println("\n📍 " + city);
        System.out.println("🌡 Temp: " + weather.getTemp() + " °F");
        System.out.println("💧 Humidity: " + weather.getHumidity() + "%");
        System.out.println("☁️ " + weather.getDescription());
    }
}

