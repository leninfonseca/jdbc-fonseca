package videojuegos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class Paso21Insertar {
    public static void main(String[] args) {
        List<Videojuego> juegos = List.of(
                new Videojuego(0, "Minecraft", "PC", 2011, 29.99),
                new Videojuego(0, "Mario Kart 8 Deluxe", "Switch", 2017, 59.99),
                new Videojuego(0, "Hollow Knight", "PC", 2017, 14.99),
                new Videojuego(0, "Stardew Valley", "Switch", 2016, 14.99),
                new Videojuego(0, "Elden Ring", "PS5", 2022, 59.99)
        );
        String sql = "INSERT INTO videojuego (titulo, plataforma, anio, precio) VALUES (?, ?, ?, ?)";
        int total = 0;

        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (Videojuego juego : juegos) {
                ps.setString(1, juego.titulo());
                ps.setString(2, juego.plataforma());
                ps.setInt(3, juego.anio());
                ps.setDouble(4, juego.precio());
                int filas = ps.executeUpdate();
                total += filas;
                System.out.println(juego.titulo() + ": " + filas + " fila(s) insertada(s)");
            }
            System.out.println("Total de filas insertadas: " + total);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
