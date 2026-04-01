package Assignment.Lab5.Program12;

import javax.swing.*;
import java.awt.event.*;

public class FoodSurvey {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Food Survey");
        frame.setSize(400, 300);
        frame.setLayout(null);

        JLabel foodLabel = new JLabel("Select your favorite foods:");
        foodLabel.setBounds(20, 20, 200, 25);

        JCheckBox pizzaBox = new JCheckBox("Pizza");
        pizzaBox.setBounds(20, 50, 100, 25);

        JCheckBox burgerBox = new JCheckBox("Burger");
        burgerBox.setBounds(20, 80, 100, 25);

        JCheckBox pastaBox = new JCheckBox("Pasta");
        pastaBox.setBounds(20, 110, 100, 25);

        JLabel mealLabel = new JLabel("Select meal type:");
        mealLabel.setBounds(200, 20, 150, 25);

        JRadioButton breakfastBtn = new JRadioButton("Breakfast");
        breakfastBtn.setBounds(200, 50, 100, 25);

        JRadioButton lunchBtn = new JRadioButton("Lunch");
        lunchBtn.setBounds(200, 80, 100, 25);

        JRadioButton dinnerBtn = new JRadioButton("Dinner");
        dinnerBtn.setBounds(200, 110, 100, 25);

        // Group radio buttons
        ButtonGroup mealGroup = new ButtonGroup();
        mealGroup.add(breakfastBtn);
        mealGroup.add(lunchBtn);
        mealGroup.add(dinnerBtn);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(150, 160, 100, 30);

        JLabel resultLabel = new JLabel("");
        resultLabel.setBounds(20, 200, 350, 25);

        frame.add(foodLabel);
        frame.add(pizzaBox);
        frame.add(burgerBox);
        frame.add(pastaBox);
        frame.add(mealLabel);
        frame.add(breakfastBtn);
        frame.add(lunchBtn);
        frame.add(dinnerBtn);
        frame.add(submitBtn);
        frame.add(resultLabel);

        submitBtn.addActionListener(e -> {
            StringBuilder foods = new StringBuilder("Foods: ");
            if (pizzaBox.isSelected()) foods.append("Pizza ");
            if (burgerBox.isSelected()) foods.append("Burger ");
            if (pastaBox.isSelected()) foods.append("Pasta ");

            String meal = "Meal: ";
            if (breakfastBtn.isSelected()) meal += "Breakfast";
            else if (lunchBtn.isSelected()) meal += "Lunch";
            else if (dinnerBtn.isSelected()) meal += "Dinner";
            else meal += "None";

            resultLabel.setText(foods + " | " + meal);
        });

        frame.setVisible(true);
    }
}