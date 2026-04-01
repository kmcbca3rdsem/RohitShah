package Assignment.Lab5.Program3;

import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class Form {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Form");
        frame.setSize(300, 250);
        frame.setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 80, 25);
        JTextField nameField = new JTextField();
        nameField.setBounds(100, 20, 150, 25);

        JCheckBox terms = new JCheckBox("Accept Terms");
        terms.setBounds(20, 60, 200, 25);

        JButton submit = new JButton("Submit");
        submit.setBounds(80, 100, 100, 30);

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(terms);
        frame.add(submit);

        // Button Action
        submit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (terms.isSelected()) {
                    try {
                        FileWriter fw = new FileWriter("bcathird.txt", true);
                        fw.write("Name: " + nameField.getText() + "\n");
                        fw.close();
                        JOptionPane.showMessageDialog(frame, "Saved!");
                    } catch (Exception ex) {
                        System.out.println(ex);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Please accept the terms and condition first");
                }
            }
        });

        frame.setVisible(true);
    }
}