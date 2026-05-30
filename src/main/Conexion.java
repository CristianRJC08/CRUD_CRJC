package main;

// Importar librerias
import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    
    // Declarar variable para la conexion
    // Es de tipo null porque aun no existe ninguna conexion
    Connection conx = null;

    // Variables para almacenar los datos que se utilizaran para la base de datos
    String user = "root";
    String password = "123456789";
    String bd = "CRUD_CRJC";
    String host = "localhost";
    String puerto = "3306";

    // variable que almacena la url de conexion a la base de datos
    String url = "jdbc:mysql://" + host + ":" + puerto + "/" + bd;

    public Connection establecerConexion() {

        // codigo que puede generar un error
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conx = DriverManager.getConnection(url, user, password);

            System.out.println("Se conectó correctamente");

            // se ejecuta si ocurre un error al intentar conectarse a la base de datos de MySQL
        } catch (Exception e) {

            System.out.println("Error de conexión: " + e.toString());
        }

        // Devuelve la conexion
        return conx;
    }
}