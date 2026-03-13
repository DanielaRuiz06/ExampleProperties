package co.edu.uptc.ejemplo;

public class Main {

    public static void main(String[] args) {

        System.out.println("------- Lectura de Propiedades -------");
        PropertyReader reader = new PropertyReader();

        reader.readProperty("app.name");
        reader.readProperty("app.environment");
        reader.readProperty("db.host");
        reader.readProperty("db.port");
        reader.readProperty("app.support", "(not configured)");

        reader.readAll();

        System.out.println("┌─ 2. WRITING NEW PROPERTIES ───────────────");
        PropertyWriter writer = new PropertyWriter();

        writer.write("app.support.email", "support@company.com"); // new
        writer.write("app.support.phone", "123-456-789");          // new
        writer.write("db.host", "other.server.com");               // exists → warns

        System.out.println("\n┌─ 3. MODIFYING PROPERTIES ─────────────────");
        PropertyModifier modifier = new PropertyModifier();

        modifier.modify("app.environment", "testing");     // exists → modifies
        modifier.modify("server.port", "9090");            // exists → modifies
        modifier.modify("app.new.key", "value");           // not exists → warns

        System.out.println("\n┌─ 4. FINAL VERIFICATION ───────────────────");
        reader.readProperty("app.environment");       // should show "testing"
        reader.readProperty("server.port");           // should show "9090"
        reader.readProperty("app.support.email");     // should show the written email

    }
}