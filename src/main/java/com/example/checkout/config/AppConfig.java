package com.example.checkout.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class AppConfig {
    private final Map<String, String> values;

    private AppConfig(Map<String, String> values) {
        this.values = values;
    }

    public static AppConfig fromDotEnv(Path envFile) {
        if (!Files.exists(envFile)) {
            throw new IllegalStateException("Missing .env file. Copy .env.example to .env before running the app.");
        }

        try {
            Map<String, String> values = new HashMap<>();
            for (String line : Files.readAllLines(envFile)) {
                if (line.isBlank() || line.trim().startsWith("#")) {
                    continue;
                }
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    values.put(parts[0].trim(), parts[1].trim());
                }
            }
            return new AppConfig(values);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + envFile, e);
        }
    }

    public Path productsFile() {
        return pathValue("PRODUCTS_FILE");
    }

    public Path discountsFile() {
        return pathValue("DISCOUNTS_FILE");
    }


    private Path pathValue(String key) {
        return Path.of(required(key));
    }

    private String required(String key) {
        String value = values.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required config value: " + key);
        }
        return value;
    }
}
