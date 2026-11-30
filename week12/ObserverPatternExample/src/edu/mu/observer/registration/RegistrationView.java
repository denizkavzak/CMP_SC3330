package edu.mu.observer.registration;

import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class RegistrationView
        extends JFrame
        implements UserRegistryObserver {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton registerButton;

    private JLabel messageLabel;

    private JTextArea usersArea;

    public RegistrationView() {

        setTitle("MVC + Observer Registration");

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setBounds(100, 100, 500, 400);

        contentPane = new JPanel();

        contentPane.setBorder(
                new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);

        contentPane.setLayout(null);


        JLabel usernameLabel =
                new JLabel("Username:");

        usernameLabel.setBounds(
                20, 30, 80, 25);

        contentPane.add(usernameLabel);


        usernameField =
                new JTextField();

        usernameField.setBounds(
                110, 30, 180, 25);

        contentPane.add(usernameField);


        JLabel passwordLabel =
                new JLabel("Password:");

        passwordLabel.setBounds(
                20, 70, 80, 25);

        contentPane.add(passwordLabel);


        passwordField =
                new JPasswordField();

        passwordField.setBounds(
                110, 70, 180, 25);

        contentPane.add(passwordField);


        registerButton =
                new JButton("Register");

        registerButton.setBounds(
                110, 110, 120, 30);

        contentPane.add(registerButton);


        messageLabel =
                new JLabel("");

        messageLabel.setBounds(
                20, 150, 400, 25);

        contentPane.add(messageLabel);


        JLabel usersLabel =
                new JLabel("Registered Users:");

        usersLabel.setBounds(
                20, 190, 150, 25);

        contentPane.add(usersLabel);


        usersArea =
                new JTextArea();

        usersArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(usersArea);

        scrollPane.setBounds(
                20, 220, 430, 110);

        contentPane.add(scrollPane);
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


    public void showMessage(
            String message) {

        messageLabel.setText(message);
    }


    public void showError(
            String message) {

        messageLabel.setText(
                "Error: " + message);
    }


    @Override
    public void usersChanged(
            List<User> users) {

        usersArea.setText("");

        for (User user : users) {

            usersArea.append(
                    user.getName() + "\n");
        }
    }
}