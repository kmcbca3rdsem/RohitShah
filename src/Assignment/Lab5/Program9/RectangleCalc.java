package Assignment.Lab5.Program9;

import javax.swing.*;
import java.awt.event.*;

public class RectangleCalc {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Rectangle Calculator");
        frame.setSize(350, 250);
        frame.setLayout(null);

        JLabel lengthLabel = new JLabel("Length:");
        lengthLabel.setBounds(20, 20, 80, 25);
        JTextField lengthField = new JTextField();
        lengthField.setBounds(120, 20, 150, 25);

        JLabel widthLabel = new JLabel("Width:");
        widthLabel.setBounds(20, 60, 80, 25);
        JTextField widthField = new JTextField();
        widthField.setBounds(120, 60, 150, 25);

        JButton areaBtn = new JButton("Calculate Area");
        areaBtn.setBounds(20, 100, 130, 30);

        JButton perimeterBtn = new JButton("Calculate Perimeter");
        perimeterBtn.setBounds(170, 100, 150, 30);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(20, 150, 300, 25);

        frame.add(lengthLabel);
        frame.add(lengthField);
        frame.add(widthLabel);
        frame.add(widthField);
        frame.add(areaBtn);
        frame.add(perimeterBtn);
        frame.add(resultLabel);

        areaBtn.addActionListener(e -> {
            try {
                double length = Double.parseDouble(lengthField.getText());
                double width = Double.parseDouble(widthField.getText());
                double area = length * width;
                resultLabel.setText("Area = " + area);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input!");
            }
        });

        perimeterBtn.addActionListener(e -> {
            try {
                double length = Double.parseDouble(lengthField.getText());
                double width = Double.parseDouble(widthField.getText());
                double perimeter = 2 * (length + width);
                resultLabel.setText("Perimeter = " + perimeter);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input!");
            }
        });

        frame.setVisible(true);
    }
}