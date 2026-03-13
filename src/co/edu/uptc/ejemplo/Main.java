package co.edu.uptc.ejemplo;

public class Main {

    public static void main(String[] args) {
       System.out.println(PropertyManager.props.getProperty("db.user"));
    }
}
