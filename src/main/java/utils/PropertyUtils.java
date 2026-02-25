package utils;

import constants.FrameworkConstants;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyUtils {

    private static Properties properties = new Properties();

    static {
        try {
            FileInputStream fis = new FileInputStream(FrameworkConstants.CONFIG_PATH);
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Property File Load Failed");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
