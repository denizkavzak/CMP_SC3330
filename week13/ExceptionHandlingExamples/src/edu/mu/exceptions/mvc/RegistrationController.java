package edu.mu.exceptions.mvc;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationController {

    private final UserRegistry model;
    private final RegistrationView view;

    public RegistrationController(UserRegistry model, RegistrationView view) {
        this.model = model;
        this.view = view;
        view.addRegisterListener(new RegisterListener());
    }

    private class RegisterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String name = view.getUsername();
                String password = view.getPassword();

                // The Controller does not decide whether the username is valid or duplicate.
                User user = new User(name, password);
                model.addUser(user);

                view.showMessage(name + " registered successfully");

                System.out.println("Registered users: " + model.getUsers());

            // It handles whatever domain/input error comes back.
            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());

            } catch (DuplicateUserException ex) {
                view.showError(ex.getMessage());
            }
        }
    }
}