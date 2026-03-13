package co.edu.uptc.ejemplo;

import java.io.*;
import java.util.Properties;

public class ConfigurationApp {

    private static final String ARCHIVE_DEFAULTS = "/app-defaults.properties";
    private static final String ARCHIVE_EXTERN = "config/app-config.properties";
    private static final String PROP_SYSTEM_CONFIG = "app.config";

    private final static Properties properties = new Properties();
    private String ExternalFilePath = null;

    private ConfigurationApp() {
    }

    static {
        try (InputStream input = ConfigurationApp.class.getResourceAsStream(ARCHIVE_DEFAULTS)) {
            properties.load(input);
            System.out.println("Defaults cargados.");
        } catch (IOException e) {
            System.err.println("No se encontraron los valores por defecto" + e.getMessage());
        }

        File externFile = new File(ARCHIVE_EXTERN);
        if (externFile.exists()) {
            try (FileInputStream inputStream = new FileInputStream(externFile)) {
                properties.load(inputStream);
                System.out.println("Configuracion externa cargada.");
            } catch (IOException e) {
                System.err.println("Error al cargar la configuracion externa: " + e.getMessage());
            }
        } else {
            System.out.println("Sin configuracion externa, se usan valores por defecto.");
        }

    }

    public static String getProperty(String clave) {
        String inConsole = System.getProperty(clave);
        if (inConsole != null) {
            System.out.println("Valor en consola: " + clave + "=" + inConsole);
            return inConsole;
        }
        return properties.getProperty(clave);
    }

    public static String getProperty(String clave, String valorDefault) {
        String inConsole = System.getProperty(clave);
        if (inConsole != null) {
            System.out.println("Valor en consola: " + clave + "=" + inConsole);
            return inConsole;
        }
        return properties.getProperty(clave, valorDefault);


    }
}