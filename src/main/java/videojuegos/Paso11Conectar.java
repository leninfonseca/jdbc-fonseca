package videojuegos;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class Paso11Conectar {
    public static void main(String[] args) {
        try (Connection con = Conexion.abrir()) {
            DatabaseMetaData datos = con.getMetaData();
            System.out.println("Gestor: " + datos.getDatabaseProductName());
            System.out.println("Versión: " + datos.getDatabaseMajorVersion()
                    + "." + datos.getDatabaseMinorVersion());
            System.out.println("URL: " + datos.getURL());
            System.out.println("Usuario: " + datos.getUserName());
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
