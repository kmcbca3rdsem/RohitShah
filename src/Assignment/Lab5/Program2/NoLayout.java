package Assignment.Lab5.Program2;

import javax.swing.*;

public class NoLayout {
    public static void main(String[] args) {
        JFrame frame = new JFrame("No Layout");
        frame.setSize(300, 200);
        frame.setLayout(null);

        JButton button1 = new JButton("OK");
        button1.setBounds(50, 50, 80, 30);

        JButton button2 = new JButton("Cancel");
        button2.setBounds(150, 50, 100, 30);

        frame.add(button1);
        frame.add(button2);

        frame.setVisible(true);
    }
}