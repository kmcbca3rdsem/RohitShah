package Assignment.Lab5.Program11;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculator");
        frame.setSize(300, 400);
        frame.setLayout(new BorderLayout());

        JTextField display = new JTextField();
        frame.add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0",".","=","+"
        };

        // Variables to store first number and operator
        final double[] num1 = new double[1];
        final String[] operator = new String[1];

        for (String text : buttons) {
            JButton btn = new JButton(text);
            panel.add(btn);

            btn.addActionListener(e -> {
                String cmd = e.getActionCommand();

                if ("0123456789.".contains(cmd)) {
                    display.setText(display.getText() + cmd);
                } else if ("+-*/".contains(cmd)) {
                    num1[0] = Double.parseDouble(display.getText());
                    operator[0] = cmd;
                    display.setText("");
                } else if (cmd.equals("=")) {
                    double num2 = Double.parseDouble(display.getText());
                    double result = switch (operator[0]) {
                        case "+" -> num1[0] + num2;
                        case "-" -> num1[0] - num2;
                        case "*" -> num1[0] * num2;
                        case "/" -> num1[0] / num2;
                        default -> 0;
                    };
                    display.setText("" + result);
                }
            });
        }

        frame.add(panel, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}