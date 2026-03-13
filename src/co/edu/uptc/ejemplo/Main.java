package co.edu.uptc.ejemplo;


public class Main {
    public static void main(String[] args) {

        System.out.println("------------Propiedades Individuales---------");
        System.out.println("Aplicación : " + ConfigurationApp.getProperty("app.nombre"));
        System.out.println("Ambiente   : " + ConfigurationApp.getProperty("app.ambiente"));

        System.out.println("------------Propiedad Archivo externo---------");
        System.out.println("Soporte    : " + ConfigurationApp.getProperty("app.soporte.email", "(no configurado)"));


    }

}
