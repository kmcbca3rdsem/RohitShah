package Assignment.Lab5.Program5;

import javax.swing.*;
import java.awt.event.*;

public class EvenOddChecker {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Even Odd Checker");
        frame.setSize(300, 200);
        frame.setLayout(null);

        JLabel label = new JLabel("Enter number:");
        label.setBounds(20, 20, 120, 25);

        JTextField inputField = new JTextField();
        inputField.setBounds(140, 20, 100, 25);

        JButton checkButton = new JButton("Check");
        checkButton.setBounds(90, 60, 100, 30);

        JLabel resultLabel = new JLabel("");
        resultLabel.setBounds(80, 110, 200, 25);

        frame.add(label);
        frame.add(inputField);
        frame.add(checkButton);
        frame.add(resultLabel);

        // Button action
        checkButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int num = Integer.parseInt(inputField.getText());
                if (num % 2 == 0)
                    resultLabel.setText("Number is Even");
                else
                    resultLabel.setText("Number is Odd");
            }
        });

        frame.setVisible(true);
    }
}