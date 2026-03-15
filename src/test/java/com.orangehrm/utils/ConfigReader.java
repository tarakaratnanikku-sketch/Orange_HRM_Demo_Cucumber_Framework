package com.orangehrm.utils;

import com.orangehrm.constants.FrameworkConstants;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    private static void loadConfig() {
        try {
            properties = new Properties();
            InputStream input = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream(FrameworkConstants.config_properties_File_Path);

            if (input == null) {
                throw new RuntimeException("Config.properties not found");
            }

            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config file", e);
        }
    }

    public static String getProperty(String key) {
        if (properties == null) {
            loadConfig();
        }
        return properties.getProperty(key);
    }
}
