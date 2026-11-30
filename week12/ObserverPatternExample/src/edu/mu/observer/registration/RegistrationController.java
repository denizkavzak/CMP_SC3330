package edu.mu.observer.registration;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationController {

    private final UserRegistry model;
    private final RegistrationView view;

    public RegistrationController(
            UserRegistry model,
            RegistrationView view) {

        this.model = model;
        this.view = view;

        model.addObserver(view);

        view.addRegisterListener(new RegisterListener());
    }


    private class RegisterListener
            implements ActionListener {

        @Override
        public void actionPerformed(
                ActionEvent e) {

            try {

                String name = view.getUsername();

                String password = view.getPassword();

                User user = new User(name, password);

                model.addUser(user); // Model will notify all observers

                view.showMessage(name + " registered successfully");

            } catch (
                    IllegalArgumentException ex) {

                view.showError(ex.getMessage());
            }
        }
    }
}