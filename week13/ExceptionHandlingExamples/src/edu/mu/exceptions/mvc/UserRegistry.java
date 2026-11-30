package edu.mu.exceptions.mvc;

import java.util.ArrayList;
import java.util.List;

public class UserRegistry {

    private final List<User> users = new ArrayList<>();

    public void addUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (containsUser(user.getName())) { // Model detects the domain problem
        	throw new DuplicateUserException("User '" + user.getName() + "' is already registered");
        }
        users.add(user);
    }

    private boolean containsUser(String name) {
        for (User user : users) {
            if (user.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }
}