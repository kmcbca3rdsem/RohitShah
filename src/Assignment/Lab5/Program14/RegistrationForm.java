package Assignment.Lab5.Program14;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class RegistrationForm {
    public static void main(String[] args) {

        JFrame frame = new JFrame("User Registration");
        frame.setSize(400, 300);
        frame.setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 100, 25);
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 20, 200, 25);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(20, 60, 100, 25);
        JTextField emailField = new JTextField();
        emailField.setBounds(150, 60, 200, 25);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(20, 100, 100, 25);
        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 100, 200, 25);

        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setBounds(20, 140, 130, 25);
        JPasswordField confirmField = new JPasswordField();
        confirmField.setBounds(150, 140, 200, 25);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(150, 180, 100, 30);

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(confirmLabel);
        frame.add(confirmField);
        frame.add(registerBtn);

        registerBtn.addActionListener(e -> {
            String name = nameField.getText();
            String email = emailField.getText();
            String pass = new String(passField.getPassword());
            String confirmPass = new String(confirmField.getPassword());

            if (!pass.equals(confirmPass)) {
                JOptionPane.showMessageDialog(frame,
                        "Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                try (FileWriter fw = new FileWriter("users.txt", true)) {
                    fw.write("Name: " + name + ", Email: " + email + ", Password: " + pass + "\n");
                    JOptionPane.showMessageDialog(frame, "Registration Successful!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Error saving data!");
                }
            }
        });

        frame.setVisible(true);
    }
}