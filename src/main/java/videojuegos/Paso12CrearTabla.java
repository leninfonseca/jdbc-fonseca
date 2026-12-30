package videojuegos;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Paso12CrearTabla {
    public static void main(String[] args) {
        String borrar = "DROP TABLE IF EXISTS videojuego";
        String crear = """
                CREATE TABLE videojuego (
                    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                    titulo VARCHAR(100) NOT NULL,
                    plataforma VARCHAR(20) NOT NULL,
                    anio INT,
                    precio DECIMAL(6,2) NOT NULL CHECK (precio >= 0)
                )
                """;

        try (Connection con = Conexion.abrir();
             Statement consulta = con.createStatement()) {
            System.out.println("DROP TABLE: " + consulta.executeUpdate(borrar));
            System.out.println("CREATE TABLE: " + consulta.executeUpdate(crear));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
