package Assignment.Lab5.Program6;

import javax.swing.*;
import java.awt.event.*;

public class FactorialCube {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Factorial & Cube");
        frame.setSize(300, 200);
        frame.setLayout(null);

        JTextField inputField = new JTextField();
        inputField.setBounds(80, 20, 120, 25);

        JButton resultButton = new JButton("Result");
        resultButton.setBounds(90, 60, 100, 30);

        JLabel outputLabel = new JLabel("Output:");
        outputLabel.setBounds(80, 110, 200, 25);

        frame.add(inputField);
        frame.add(resultButton);
        frame.add(outputLabel);

        // Mouse Events
        resultButton.addMouseListener(new MouseAdapter() {

            public void mousePressed(MouseEvent e) {
                int n = Integer.parseInt(inputField.getText());
                int fact = 1;
                for (int i = 1; i <= n; i++)
                    fact *= i;
                outputLabel.setText("Factorial: " + fact);
            }

            public void mouseReleased(MouseEvent e) {
                int n = Integer.parseInt(inputField.getText());
                int cube = n * n * n;
                outputLabel.setText("Cube: " + cube);
            }
        });

        frame.setVisible(true);
    }
}