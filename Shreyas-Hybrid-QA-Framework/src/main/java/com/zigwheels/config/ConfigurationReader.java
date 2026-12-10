package com.zigwheels.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Centralized configuration reader.
 * Precedence: JVM System Property (-Dkey=value) > Environment Variable > config.properties.
 */
public final class ConfigurationReader {

    private static final String DEFAULT_CONFIG_PATH = "src/test/resources/config/config.properties";
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = new FileInputStream(DEFAULT_CONFIG_PATH)) {
            PROPERTIES.load(input);
        } catch (IOException e) {
            try (InputStream classpathStream = ConfigurationReader.class
                    .getClassLoader()
                    .getResourceAsStream("config/config.properties")) {
                if (classpathStream != null) {
                    PROPERTIES.load(classpathStream);
                } else {
                    throw new IllegalStateException("Unable to load config.properties from path or classpath", e);
                }
            } catch (IOException ex) {
                throw new IllegalStateException("Failed to load config.properties", ex);
            }
        }
    }

    private ConfigurationReader() {
    }

    public static String get(String key) {
        String sysVal = System.getProperty(key);
        if (sysVal != null && !sysVal.isBlank()) {
            return sysVal.trim();
        }
        String envVal = System.getenv(key.toUpperCase().replace('.', '_'));
        if (envVal != null && !envVal.isBlank()) {
            return envVal.trim();
        }
        String propVal = PROPERTIES.getProperty(key);
        return propVal != null ? propVal.trim() : "";
    }

    public static String getOrDefault(String key, String defaultValue) {
        String value = get(key);
        return value.isEmpty() ? defaultValue : value;
    }

    public static int getInt(String key, int defaultValue) {
        String value = get(key);
        if (value.isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = get(key);
        return value.isEmpty() ? defaultValue : Boolean.parseBoolean(value);
    }
}
