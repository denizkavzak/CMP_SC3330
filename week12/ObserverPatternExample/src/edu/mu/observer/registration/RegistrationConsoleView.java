package edu.mu.observer.registration;

import java.util.List;

public class RegistrationConsoleView implements UserRegistryObserver{

	@Override
	public void usersChanged(List<User> users) {
        System.out.println(
                "Registered users:");

        for (User user : users) {
            System.out.println(
                    "- " + user.getName());
        }

        System.out.println();
	}

}
