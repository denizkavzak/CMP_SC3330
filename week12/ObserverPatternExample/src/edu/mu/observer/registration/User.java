package edu.mu.observer.registration;

public class User {

    private final String name;
    private final String password;

    public User(String name, String password) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Name cannot be blank");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException(
                    "Password cannot be blank");
        }

        this.name = name;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return name;
    }
}