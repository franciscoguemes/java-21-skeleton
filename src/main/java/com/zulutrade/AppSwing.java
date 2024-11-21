package com.zulutrade;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AppSwing {
    public static void main(String[] args) {
        // Create the main JFrame
        JFrame frame = new JFrame("Hello Swing App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 150);
        frame.setLayout(new FlowLayout());

        // Create a JLabel for instructions
        JLabel label = new JLabel("Enter your name:");
        frame.add(label);

        // Create a JTextField for name input
        JTextField nameField = new JTextField(15);
        frame.add(nameField);

        // Create a JButton for greeting
        JButton greetButton = new JButton("Greet");
        frame.add(greetButton);

        // Add an ActionListener to the button
        greetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Hello World!!!", "Greeting", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Hello " + name + "!", "Greeting", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        // Make the frame visible
        frame.setVisible(true);

        // Place the frame on the center of the screen
        frame.setLocationRelativeTo(null);
    }
}
