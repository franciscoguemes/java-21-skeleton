package com.zulutrade.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private static final String ENV = System.getProperty("env", "local");
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream commonInput = ConfigLoader.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (commonInput == null) {
                throw new IllegalStateException("Could not find common properties file");
            }
            PROPERTIES.load(commonInput);  // Load common properties first
        } catch (IOException e) {
            throw new RuntimeException("Error loading common properties", e);
        }

        try (InputStream input = ConfigLoader.class.getClassLoader()
                .getResourceAsStream("application-" + ENV + ".properties")) {
            if (input == null) {
                throw new IllegalStateException("Could not find application properties for environment: " + ENV);
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Error loading properties", e);
        }
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }
}

