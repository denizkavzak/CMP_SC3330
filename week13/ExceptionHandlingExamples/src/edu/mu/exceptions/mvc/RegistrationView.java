package edu.mu.exceptions.mvc;

import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class RegistrationView extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton registerButton;

    private JLabel messageLabel;

    public RegistrationView() {

        setTitle("User Registration");
        setSize(450, 280);
        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        JLabel usernameLabel =
                new JLabel("Username:");

        usernameLabel.setBounds(
                30, 30, 80, 25);

        add(usernameLabel);


        usernameField =
                new JTextField();

        usernameField.setBounds(
                120, 30, 180, 25);

        add(usernameField);


        JLabel passwordLabel =
                new JLabel("Password:");

        passwordLabel.setBounds(
                30, 70, 80, 25);

        add(passwordLabel);


        passwordField =
                new JPasswordField();

        passwordField.setBounds(
                120, 70, 180, 25);

        add(passwordField);


        registerButton =
                new JButton("Register");

        registerButton.setBounds(
                120, 115, 110, 30);

        add(registerButton);


        messageLabel =
                new JLabel("");

        messageLabel.setBounds(
                30, 165, 380, 30);

        add(messageLabel);
    }

    public String getUsername() {
        return usernameField.getText();
    }

    public String getPassword() {
        return new String(
                passwordField.getPassword());
    }

    public void addRegisterListener(
            ActionListener listener) {

        registerButton.addActionListener(
                listener);
    }

    public void showMessage(String message) {

        messageLabel.setText(
                message);
    }

    public void showError(String message) {

        messageLabel.setText(
                "Error: " + message);
    }
}