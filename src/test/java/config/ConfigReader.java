package config;


import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    public ConfigReader() {

    }
    private static final Properties properties = new Properties();

    static {
        try (InputStream inputStream = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("Config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("Config.properties file not found in src/test/resources");
            }

            properties.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load Config.properties file", e);
        }
    }
    public static String get(String key) {
        String value = System.getProperty(key);

        if (value != null) {
            return value;
        }

        return properties.getProperty(key);
    }
    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
