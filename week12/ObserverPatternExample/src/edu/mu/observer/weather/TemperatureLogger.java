package edu.mu.observer.weather;

public class TemperatureLogger implements Observer {

    @Override
    public void update(float temperature) {

        System.out.println(
                "Logging temperature: "
                + temperature);
    }
}