package co.edu.uptc.ejemplo;
import java.io.*;
import java.util.Properties;

public class PropertyManager {

    private static PropertyManager instance;

    private static final String EXTERNAL_PATH = "config/app-config.properties";

    private final Properties properties;

    private PropertyManager() {
        properties = new Properties();
        loadDefaults();
        loadExternal();
    }

    public static PropertyManager getInstance() {
        if (instance == null) {
            instance = new PropertyManager();
        }
        return instance;
    }

    private void loadDefaults() {
        try (InputStream is = getClass().getResourceAsStream("/app-defaults.properties")) {
            properties.load(new InputStreamReader(is, "UTF-8"));
            System.out.println("✓ Default properties loaded.");
        } catch (IOException e) {
            throw new RuntimeException("ERROR: app-defaults.properties not found.", e);
        }
    }

    private void loadExternal() {
        File file = new File(EXTERNAL_PATH);
        if (file.exists()) {
            try (FileInputStream fis = new FileInputStream(file);
                 InputStreamReader reader = new InputStreamReader(fis, "UTF-8")) {
                properties.load(reader);
                System.out.println("✓ External config loaded: " + file.getAbsolutePath());
            } catch (IOException e) {
                System.err.println("✗ Error reading external config: " + e.getMessage());
            }
        } else {
            System.out.println("⚠ No external config found. Using defaults only.");
        }
    }

    public Properties getProperties() {
        return properties;
    }

    public String read(String key) {
        String fromConsole = System.getProperty(key);
        if (fromConsole != null) {
            System.out.println("  [CONSOLE] " + key + "=" + fromConsole);
            return fromConsole;
        }
        return properties.getProperty(key);
    }

    public String read(String key, String defaultValue) {
        String fromConsole = System.getProperty(key);
        if (fromConsole != null) {
            System.out.println("  [CONSOLE] " + key + "=" + fromConsole);
            return fromConsole;
        }
        return properties.getProperty(key, defaultValue);
    }

    public String getExternalPath() {
        return EXTERNAL_PATH;
    }
}
