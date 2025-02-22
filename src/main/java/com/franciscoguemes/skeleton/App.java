package com.franciscoguemes.skeleton;

import com.franciscoguemes.skeleton.utils.ConfigLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Entry point for your application demonstrating Java features. */
public class App {
    private static final Logger log = LoggerFactory.getLogger(App.class);

    // Example record for demonstration
    record Person(String name, int age) {}

    public static void main(String[] args) {
        // Using a regular thread instead of a virtual thread
        new Thread(() -> {
            log.debug("Running in a thread...");
            demonstrateJavaFeatures();
        }).start();
    }

    private static void demonstrateJavaFeatures() {
        log.debug("Application started...");
        
        // Standard string formatting example
        String name = ConfigLoader.get("author");
        String host = ConfigLoader.get("host");
        String message = String.format("Hello from %s, this app was written by %s", host, name);
        log.info(message);

        // Using traditional if-else for record handling
        var person = new Person("John", 25);
        String description;
        if (person.age < 18) {
            description = String.format("%s is under 18", person.name);
        } else {
            description = String.format("%s is %d years old", person.name, person.age);
        }
        log.info(description);

        log.debug("Application finished...");
    }
}
