package org;

import javax.swing.*;

public class Swing {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Addition");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel label1 = new JLabel("First number:");
        JLabel label2 = new JLabel("Second number:");

        JTextField textbox1 = new JTextField();
        JTextField textbox2 = new JTextField();

        JButton button = new JButton("Add");
        JLabel result = new JLabel("Result:");

        label1.setBounds(30, 30, 120, 30);
        textbox1.setBounds(150, 30, 180, 30);

        label2.setBounds(30, 80, 120, 30);
        textbox2.setBounds(150, 80, 180, 30);

        button.setBounds(150, 130, 100, 30);
        result.setBounds(150, 180, 200, 30);

        button.addActionListener(e -> {

            int a = Integer.parseInt(textbox1.getText());
            int b = Integer.parseInt(textbox2.getText());

            int sum = a + b;

            result.setText("Result: " + sum);
        });

        frame.add(label1);
        frame.add(label2);
        frame.add(textbox1);
        frame.add(textbox2);
        frame.add(button);
        frame.add(result);

        frame.setVisible(true);
    }
}
