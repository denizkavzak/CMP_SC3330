package edu.mu.observer.registration;

public interface Subject {
    void registerObserver(UserRegistryObserver observer);

    void removeObserver(UserRegistryObserver observer);

    void notifyObservers();
}
