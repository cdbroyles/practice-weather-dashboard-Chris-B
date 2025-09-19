package org.example;

import org.springframework.web.client.RestTemplate;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    // private static final BetterStudentManager manager = new BetterStudentManager();

    private static String city = "";
    private static final RestTemplate restTemplate = new RestTemplate();

    public static void main(String[] args) {
        mainMenu();
    }

    public static void mainMenu() {
        System.out.println('\n');
        System.out.println("Please type in the numeral corresponding to one of the following options:");
        System.out.println("1. Select City");
        System.out.println("2. Display Weather Summary for Selected City");
        System.out.println("3. Exit");

        String option = scanner.nextLine();

        if (option.equals("1")) {
            selectCity();
        } else if (option.equals("2")) {
            displayWeather();
        } else if (option.equals("3")) {
            System.exit(0);
        } else {
            System.out.println('\n');
            System.out.println("Invalid option");
        }
    }

    public static void selectCity() {
        System.out.println('\n');
        System.out.println("Please type in the numeral corresponding to one of the following options:");
        System.out.println("1. St. Louis");
        System.out.println("2. Kansas City");
        System.out.println("3. Go Back");

        String cityOption = scanner.nextLine();

        if (cityOption.equals("1")) {
            System.out.println('\n');
            setCity("STL");
            System.out.println("City is now set to St. Louis");
            mainMenu();
        } else if (cityOption.equals("2")) {
            System.out.println('\n');
            setCity("KC");
            System.out.println("City is now set to Kansas City");
            mainMenu();
        } else if (cityOption.equals("3")) {
            System.out.println('\n');
            mainMenu();
        } else {
            System.out.println('\n');
            System.out.println("Invalid option");
        }
    }

    public static void displayWeather() {
        if (city.equals("STL")) {
            String url = "https://api.openweathermap.org/data/2.5/weather?lat=38.627&lon=-90.1994&units=imperial&appid=0d0c0d9768f97d91adbb67704da39632";
            WeatherResponse weather = restTemplate.getForObject(url, WeatherResponse.class);
            System.out.println('\n');
            System.out.println("Weather for " + weather.getName() + ":");
            System.out.println("Temperature: " + weather.getMain().getTemp() + "°F");
            System.out.println("Humidity: " + weather.getMain().getHumidity() + "%");
            System.out.println("Wind Speed: " + weather.getWind().getSpeed() + "mph");
            System.exit(0);
        } else if (city.equals("KC")) {
            String url = "https://api.openweathermap.org/data/2.5/weather?lat=39.0997&lon=-94.5786&units=imperial&appid=0d0c0d9768f97d91adbb67704da39632";
            WeatherResponse weather = restTemplate.getForObject(url, WeatherResponse.class);
            System.out.println('\n');
            System.out.println("Weather for " + weather.getName() + ":");
            System.out.println("Temperature: " + weather.getMain().getTemp() + "°F");
            System.out.println("Humidity: " + weather.getMain().getHumidity() + "%");
            System.out.println("Wind Speed: " + weather.getWind().getSpeed() + "mph");
            System.exit(0);
        } else {
            System.out.println("Please select a city first in the main menu");
            mainMenu();
        }
    }

    public String getCity() {
        return city;
    }

    public static void setCity(String city) {
        Main.city = city;
    }
}