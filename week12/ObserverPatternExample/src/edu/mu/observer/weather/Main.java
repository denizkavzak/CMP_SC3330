package edu.mu.observer.weather;

// weather station
public class Main {

    public static void main(String[] args) {

        WeatherData weatherData = new WeatherData(); // subject to be subscribed

        CurrentConditionsDisplay display = new CurrentConditionsDisplay();

        TemperatureLogger logger = new TemperatureLogger();

        weatherData.registerObserver(display);
        weatherData.registerObserver(logger);

        weatherData.setTemperature(80);
        weatherData.setTemperature(72);
    }
}
