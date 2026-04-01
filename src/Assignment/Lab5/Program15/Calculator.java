package Assignment.Lab5.Program15;

import javax.swing.*;
import java.awt.event.*;

public class Calculator {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Calculator");
        frame.setSize(300, 200);
        frame.setLayout(null);

        JLabel num1Label = new JLabel("Number 1:");
        num1Label.setBounds(20, 20, 80, 25);
        JTextField num1Field = new JTextField();
        num1Field.setBounds(120, 20, 120, 25);

        JLabel num2Label = new JLabel("Number 2:");
        num2Label.setBounds(20, 60, 80, 25);
        JTextField num2Field = new JTextField();
        num2Field.setBounds(120, 60, 120, 25);

        JButton productBtn = new JButton("Product");
        productBtn.setBounds(20, 100, 100, 30);

        JButton quotientBtn = new JButton("Quotient");
        quotientBtn.setBounds(140, 100, 100, 30);

        frame.add(num1Label);
        frame.add(num1Field);
        frame.add(num2Label);
        frame.add(num2Field);
        frame.add(productBtn);
        frame.add(quotientBtn);

        // Product button action
        productBtn.addActionListener(e -> {
            try {
                double n1 = Double.parseDouble(num1Field.getText());
                double n2 = Double.parseDouble(num2Field.getText());
                double product = n1 * n2;
                JOptionPane.showMessageDialog(frame, "Product = " + product);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter valid numbers!");
            }
        });

        // Quotient button action
        quotientBtn.addActionListener(e -> {
            try {
                double n1 = Double.parseDouble(num1Field.getText());
                double n2 = Double.parseDouble(num2Field.getText());
                if (n2 == 0) {
                    JOptionPane.showMessageDialog(frame, "Division by zero not allowed!");
                    return;
                }
                double quotient = n1 / n2;
                JOptionPane.showMessageDialog(frame, "Quotient = " + quotient);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter valid numbers!");
            }
        });

        frame.setVisible(true);
    }
}