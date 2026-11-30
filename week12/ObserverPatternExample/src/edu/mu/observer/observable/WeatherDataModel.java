package edu.mu.observer.observable;

import java.util.Observable;

@SuppressWarnings("deprecation")
public class WeatherDataModel extends Observable {

    private float temperature;

    public float getTemperature() {
        return temperature;
    }

    public void setTemperature(float temperature) {

        this.temperature = temperature;

        // Tell Observable that something actually changed
        setChanged();

        // Notify every registered Observer
        notifyObservers(temperature);
    }
}
