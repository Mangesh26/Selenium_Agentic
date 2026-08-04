package com.example.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class TestConfig {
    private static final Properties PROPERTIES = loadProperties();

    private static Properties loadProperties() {
        Properties properties = new Properties();
        loadFromClasspath(properties, "config/config.properties");
        loadFromFileSystem(properties, Paths.get("src/test/java/com/example/resource/config/config.properties"));
        loadFromFileSystem(properties, Paths.get("src/test/resources/config/config.properties"));
        loadFromFileSystem(properties, Paths.get("config/config.properties"));
        return properties;
    }

    private static void loadFromClasspath(Properties properties, String resourceName) {
        try (InputStream inputStream = TestConfig.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (inputStream != null) {
                properties.load(inputStream);
            }
        } catch (IOException e) {
            throw new RuntimeException("Unable to load test configuration from classpath", e);
        }
    }

    private static void loadFromFileSystem(Properties properties, Path path) {
        try {
            Path resolvedPath = path.toAbsolutePath().normalize();
            if (Files.exists(resolvedPath)) {
                try (InputStream inputStream = Files.newInputStream(resolvedPath)) {
                    properties.load(inputStream);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Unable to load test configuration from file system: " + path, e);
        }
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        return PROPERTIES.getProperty(key, defaultValue);
    }

    public static int getInt(String key, int defaultValue) {
        String value = PROPERTIES.getProperty(key);
        if (value == null) {
            return defaultValue;
        }
        return Integer.parseInt(value);
    }
}
