package com.zulutrade;

import com.zulutrade.utils.ConfigLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AppSwing {

    private static final Logger logger = LoggerFactory.getLogger(AppSwing.class);

    public static void main(String[] args) {

        logger.debug("Application started...");
        String author = ConfigLoader.get("author");
        String host = ConfigLoader.get("host");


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
                if(name.isEmpty()){
                    name = "World";
                }
                String msg = String.format("Hello %s!!!, Greetings from %s. This app was written by %s", name, host, author);
                logger.info(msg);
                JOptionPane.showMessageDialog(frame, msg, "Greeting", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Make the frame visible
        frame.setVisible(true);

        // Place the frame on the center of the screen
        frame.setLocationRelativeTo(null);

        // Add shutdown hook
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            logger.debug("Application finished...");
        }));

    }
}
