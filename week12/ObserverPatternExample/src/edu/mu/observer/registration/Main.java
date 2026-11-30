package edu.mu.observer.registration;

import java.awt.EventQueue;

public class Main {

    public static void main(String[] args) {

        EventQueue.invokeLater(
                new Runnable() {

            @Override
            public void run() {

                UserRegistry model = new UserRegistry(); // subject
                RegistrationView swingView  = new RegistrationView(); // observer 1
                
                RegistrationConsoleView consoleView = new RegistrationConsoleView(); // observer 2
                
                model.addObserver(swingView);
                model.addObserver(consoleView);

                new RegistrationController(model,swingView);
                swingView.setVisible(true);
            }
        });
    }
}
