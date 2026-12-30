package videojuegos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Paso22InsertarConId {
    public static void main(String[] args) {
        String sql = "INSERT INTO videojuego (titulo, plataforma, anio, precio) VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, "Celeste");
            ps.setString(2, "PC");
            ps.setInt(3, 2018);
            ps.setDouble(4, 19.99);

            int filas = ps.executeUpdate();
            System.out.println("Filas insertadas: " + filas);

            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    System.out.println("ID generado: " + claves.getInt(1));
                } else {
                    System.out.println("No se obtuvo el identificador generado.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
