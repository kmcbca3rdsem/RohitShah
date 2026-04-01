package Assignment.Lab5.Program4;

import javax.swing.*;
import java.awt.event.*;

public class SquareCalculator {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Square Calculator");
        frame.setSize(300, 200);
        frame.setLayout(null);

        JLabel inputLabel = new JLabel("Enter number:");
        inputLabel.setBounds(20, 20, 120, 25);

        JTextField inputField = new JTextField();
        inputField.setBounds(150, 20, 100, 25);

        JButton calculateButton = new JButton("Calculate Square");
        calculateButton.setBounds(60, 60, 160, 30);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(20, 110, 80, 25);

        JTextField resultField = new JTextField();
        resultField.setBounds(100, 110, 150, 25);
        resultField.setEditable(false);

        frame.add(inputLabel);
        frame.add(inputField);
        frame.add(calculateButton);
        frame.add(resultLabel);
        frame.add(resultField);

        // Button Action
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int num = Integer.parseInt(inputField.getText());
                int square = num * num;
                resultField.setText(String.valueOf(square));
            }
        });

        frame.setVisible(true);
    }
}