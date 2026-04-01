package Assignment.Lab5.Program13;

import javax.swing.*;
import java.awt.event.*;

public class LoginForm {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Login Form");
        frame.setSize(300, 200);
        frame.setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(20, 20, 80, 25);
        JTextField userField = new JTextField();
        userField.setBounds(120, 20, 150, 25);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(20, 60, 80, 25);
        JPasswordField passField = new JPasswordField();
        passField.setBounds(120, 60, 150, 25);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(100, 100, 100, 30);

        JLabel resultLabel = new JLabel("");
        resultLabel.setBounds(20, 140, 250, 25);

        frame.add(userLabel);
        frame.add(userField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(loginBtn);
        frame.add(resultLabel);

        loginBtn.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals("admin") && password.equals("1234")) {
                resultLabel.setText("Welcome, admin!");
            } else {
                resultLabel.setText("Invalid username or password");
            }
        });

        frame.setVisible(true);
    }
}
