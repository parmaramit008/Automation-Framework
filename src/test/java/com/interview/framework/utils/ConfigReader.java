package com.interview.framework.utils;
import java.io.FileInputStream;
import java.util.Properties;
public class ConfigReader {
    public static Properties loadConfig() {
        Properties prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return prop;
    }
}
