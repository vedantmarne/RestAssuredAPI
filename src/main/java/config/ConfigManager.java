package config;

import utils.PropertyUtils;

public class ConfigManager {

    public static String get(String key) {
        return PropertyUtils.getProperty(key);
    }
}
