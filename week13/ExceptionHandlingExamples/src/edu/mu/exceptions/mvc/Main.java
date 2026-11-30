package edu.mu.exceptions.mvc;

import java.awt.EventQueue;

public class Main {

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                UserRegistry model = new UserRegistry();
                RegistrationView view = new RegistrationView();
                new RegistrationController(model, view);

                view.setVisible(true);
            }
        });
    }
}