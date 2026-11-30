package edu.mu.observer.registration;

import java.util.ArrayList;
import java.util.List;

public class UserRegistry{ // Works as the Subject directly

    private final List<User> users;
    private final List<UserRegistryObserver> observers;

    public UserRegistry() {
        users = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public void addObserver(
            UserRegistryObserver observer) {

        observers.add(observer);
    }

    public void removeObserver(
            UserRegistryObserver observer) {

        observers.remove(observer);
    }

    public void addUser(User user) {

        if (user == null) {
            throw new IllegalArgumentException(
                    "User cannot be null");
        }

        users.add(user);

        notifyObservers();
    }

    public List<User> getUsers() {

        return new ArrayList<>(users);
    }

    private void notifyObservers() {

        List<User> copy = new ArrayList<>(users);

        for (UserRegistryObserver observer : observers) {

            observer.usersChanged(copy);
        }
    }
}
