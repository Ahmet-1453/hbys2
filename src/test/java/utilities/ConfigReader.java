package utilities;

import java.io.IOException;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    static Properties properties;

    static {
        String path = "configuration.properties";
        try {
            FileInputStream fis = new FileInputStream(path);
            properties = new Properties();
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            System.out.println("properties yolu sorunlu");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

}
