package Assignment.Lab5.Program10;

import javax.swing.*;
import java.awt.event.*;

public class StudentMarks {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Marks");
        frame.setSize(400, 300);
        frame.setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 80, 25);
        JTextField nameField = new JTextField();
        nameField.setBounds(120, 20, 200, 25);

        JLabel sub1Label = new JLabel("JAVA:");
        sub1Label.setBounds(20, 60, 80, 25);
        JTextField sub1Field = new JTextField();
        sub1Field.setBounds(120, 60, 100, 25);

        JLabel sub2Label = new JLabel("DSA:");
        sub2Label.setBounds(20, 100, 80, 25);
        JTextField sub2Field = new JTextField();
        sub2Field.setBounds(120, 100, 100, 25);

        JLabel sub3Label = new JLabel("Statistics:");
        sub3Label.setBounds(20, 140, 80, 25);
        JTextField sub3Field = new JTextField();
        sub3Field.setBounds(120, 140, 100, 25);

        JButton calcBtn = new JButton("Calculate");
        calcBtn.setBounds(120, 180, 120, 30);

        JLabel resultLabel = new JLabel("Total & Average:");
        resultLabel.setBounds(20, 220, 350, 25);

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(sub1Label);
        frame.add(sub1Field);
        frame.add(sub2Label);
        frame.add(sub2Field);
        frame.add(sub3Label);
        frame.add(sub3Field);
        frame.add(calcBtn);
        frame.add(resultLabel);

        calcBtn.addActionListener(e -> {
            try {
                int s1 = Integer.parseInt(sub1Field.getText());
                int s2 = Integer.parseInt(sub2Field.getText());
                int s3 = Integer.parseInt(sub3Field.getText());
                int total = s1 + s2 + s3;
                double avg = total / 3.0;
                resultLabel.setText("Total = " + total + ", Average = " + avg);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter valid marks!");
            }
        });

        frame.setVisible(true);
    }
}