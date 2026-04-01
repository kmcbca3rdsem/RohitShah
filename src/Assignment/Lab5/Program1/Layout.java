package Assignment.Lab5.Program1;

import javax.swing.*;
import java.awt.*;

public class Layout {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Layouts");
        frame.setSize(300, 200);
        frame.setLayout(new GridLayout(2, 1));

        JPanel gridPanel = new JPanel(new GridLayout(2, 2));
        gridPanel.add(new JButton("1"));
        gridPanel.add(new JButton("2"));


        JPanel flowPanel = new JPanel(new FlowLayout());
        flowPanel.add(new JButton("OK"));


        frame.add(gridPanel);
        frame.add(flowPanel);

        frame.setVisible(true);
    }
}