package com.orangehrm.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class ConfigReader {

    private static final Logger log = LogManager.getLogger(ConfigReader.class);
    private static ConfigReader instance;
    private final Properties props = new Properties();

    private static final String CONFIG_PATH =
            "src/test/resources/config.properties";

    private ConfigReader() {
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            props.load(fis);
            log.info("config.properties loaded successfully.");
        } catch (IOException e) {
            log.error("Failed to load config.properties: {}", e.getMessage());
            throw new RuntimeException("Config file not found: " + CONFIG_PATH, e);
        }
    }

    public static synchronized ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    public String get(String key) {
        String sysValue = System.getProperty(key);
        if (sysValue != null && !sysValue.isBlank()) {
            return sysValue.trim();
        }
        String value = props.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in config.");
        }
        return value.trim();
    }

    public String getBaseUrl()         { return get("base.url"); }
    public String getValidUsername()   { return get("valid.username"); }
    public String getValidPassword()   { return get("valid.password"); }
    public String getInvalidUsername() { return get("invalid.username"); }
    public String getInvalidPassword() { return get("invalid.password"); }
    public String getBrowser()         { return get("browser"); }
    public boolean isHeadless()        { return Boolean.parseBoolean(get("headless")); }
    public int getExplicitWait()       { return Integer.parseInt(get("explicit.wait")); }
    public int getPageLoadTimeout()    { return Integer.parseInt(get("page.load.timeout")); }
    public String getReportPath()      { return get("report.path"); }
    public String getScreenshotPath()  { return get("screenshot.path"); }
}
