package com.hr.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();
    static {
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) throw new IllegalStateException("config.properties not found");
            PROPERTIES.load(in);
        } catch (IOException e) { throw new ExceptionInInitializerError(e); }
    }
    private ConfigReader() {}
    public static String get(String key) {
        String value = System.getProperty(key);
        if (value == null || value.isBlank()) value = System.getenv(key.replaceAll("([a-z])([A-Z])", "$1_$2").toUpperCase());
        if (value == null || value.isBlank()) value = PROPERTIES.getProperty(key);
        if (value == null) throw new IllegalArgumentException("Missing configuration: " + key);
        return value.trim();
    }
    public static String baseUrl() { return get("baseUrl"); }
    public static String adminUsername() { return get("adminUsername"); }
    public static String adminPassword() { return get("adminPassword"); }
    public static String browser() { return get("browser").toLowerCase(); }
    public static boolean headless() { return Boolean.parseBoolean(get("headless")); }
    public static int explicitWaitSeconds() { return Integer.parseInt(get("explicitWaitSeconds")); }
}
