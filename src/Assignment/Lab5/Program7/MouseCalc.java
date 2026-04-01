package Assignment.Lab5.Program7;

import javax.swing.*;
import java.awt.event.*;

public class MouseCalc {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Mouse Calculator");
        frame.setSize(300, 200);
        frame.setLayout(null);

        JTextField input = new JTextField();
        input.setBounds(80, 20, 120, 25);

        JButton button = new JButton("Result");
        button.setBounds(90, 60, 100, 30);

        JLabel output = new JLabel("Output:");
        output.setBounds(80, 110, 200, 25);

        frame.add(input);
        frame.add(button);
        frame.add(output);

        button.addMouseListener(new MouseAdapter() {

            // Mouse Click → Factorial
            public void mouseClicked(MouseEvent e) {
                int n = Integer.parseInt(input.getText());
                int fact = 1;
                for (int i = 1; i <= n; i++)
                    fact *= i;
                output.setText("Factorial: " + fact);
            }

            // Mouse Release → Cube
            public void mouseReleased(MouseEvent e) {
                int n = Integer.parseInt(input.getText());
                output.setText("Cube: " + (n * n * n));
            }
        });

        frame.setVisible(true);
    }
}