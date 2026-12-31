package videojuegos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Paso42Rebaja {
    public static void main(String[] args) {
        String sql = "UPDATE videojuego SET precio = precio * 0.9 WHERE plataforma = ?";

        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "Switch");
            int filas = ps.executeUpdate();
            System.out.println("Videojuegos de Switch rebajados un 10 %: " + filas);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
