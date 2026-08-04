package com.example.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestLogger {
    private static final Path LOG_DIR = Paths.get(System.getProperty("user.dir", ".")).toAbsolutePath().normalize().resolve("logs");
    private static String currentLogFile;

    public static void initialize() {
        try {
            Files.createDirectories(LOG_DIR);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            currentLogFile = LOG_DIR.resolve("execution_" + timestamp + ".log").toString();
            Files.writeString(Paths.get(currentLogFile), "Test run started\n", StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            info("Logging initialized. Current log file: " + currentLogFile);
        } catch (IOException e) {
            throw new RuntimeException("Unable to initialize test logging", e);
        }
    }

    public static void info(String message) {
        ensureInitialized();
        append(message);
    }

    public static void error(String message, Throwable throwable) {
        ensureInitialized();
        append("ERROR: " + message + "\n" + throwable);
    }

    public static String getCurrentLogFile() {
        ensureInitialized();
        return currentLogFile;
    }

    public static void shutdown() {
        if (currentLogFile != null) {
            append("Test run completed\n");
        }
    }

    private static void ensureInitialized() {
        if (currentLogFile == null) {
            initialize();
        }
    }

    private static void append(String message) {
        try {
            Files.writeString(Paths.get(currentLogFile), message + System.lineSeparator(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException("Unable to write test log", e);
        }
    }
}
