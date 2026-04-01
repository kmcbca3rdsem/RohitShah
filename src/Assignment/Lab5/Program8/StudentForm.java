package Assignment.Lab5.Program8;

import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class StudentForm {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Form");
        frame.setSize(300, 250);
        frame.setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 80, 25);
        JTextField nameField = new JTextField();
        nameField.setBounds(100, 20, 150, 25);

        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(20, 60, 80, 25);
        JTextField ageField = new JTextField();
        ageField.setBounds(100, 60, 150, 25);

        JCheckBox agreeBox = new JCheckBox("Accept Terms");
        agreeBox.setBounds(20, 100, 200, 25);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(80, 140, 100, 30);

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(ageLabel);
        frame.add(ageField);
        frame.add(agreeBox);
        frame.add(submitBtn);

        // Button Action
        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (agreeBox.isSelected()) {
                    try {
                        FileWriter fw = new FileWriter("student.txt", true);
                        fw.write("Name: " + nameField.getText() +
                                ", Age: " + ageField.getText() + "\n");
                        fw.close();
                        JOptionPane.showMessageDialog(frame, "Data Saved");
                    } catch (Exception ex) {
                        System.out.println(ex);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Please accept the terms first");
                }
            }
        });

        frame.setVisible(true);
    }
}
