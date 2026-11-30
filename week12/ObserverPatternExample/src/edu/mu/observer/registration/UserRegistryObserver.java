package edu.mu.observer.registration;

import java.util.List;

public interface UserRegistryObserver {
	public void usersChanged(List<User> users); // update method
}
