package videojuegos;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Paso33Resumen {
    public static void main(String[] args) {
        String sql = """
                SELECT plataforma, COUNT(*) AS juegos, AVG(precio) AS media
                FROM videojuego
                GROUP BY plataforma
                ORDER BY plataforma
                """;

        try (Connection con = Conexion.abrir();
             Statement consulta = con.createStatement();
             ResultSet rs = consulta.executeQuery(sql)) {
            while (rs.next()) {
                System.out.printf("%s: %d juego(s), precio medio %.2f €%n",
                        rs.getString("plataforma"), rs.getInt("juegos"), rs.getDouble("media"));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
